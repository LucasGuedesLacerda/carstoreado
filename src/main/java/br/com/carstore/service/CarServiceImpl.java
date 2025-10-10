package br.com.carstore.service;

import br.com.carstore.dao.CarDao;
import br.com.carstore.model.CarDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService  {
 private final CarDao carDao;
    private List<CarDTO> cars;

     public CarServiceImpl(CarDao carDao) {
        this.carDao = carDao;
    }

    
   @Override
    public CarDTO save(CarDTO carDTO) {
        carDao.save(carDTO);
        return carDTO;
    }

 
    @Override
    public List<CarDTO> findAll() {

        return carDao.findAll();

    }

    @Override
    public CarDTO update(Long id, CarDTO carDTO) {

        // Remover o carro antigo
        carDao.deleteById(String.valueOf(id));

        // Adicionar o carro atualizado
        carDao.save(carDTO);

        return carDTO;
    }

    @Override
    public void deleteById(Long id) {

        carDao.deleteById(String.valueOf(id));

    }

}