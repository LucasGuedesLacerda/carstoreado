package br.com.carstore.service;

import br.com.carstore.dao.CarDao;
import br.com.carstore.model.CarDTO;
import org.springframework.stereotype.Service;

<<<<<<< HEAD
import java.util.ArrayList;
=======
>>>>>>> 67c5fbc (feat: adiciona Bootstrap para estilo e corrige bug no fluxo de edição)
import java.util.List;

@Service
public class CarServiceImpl implements CarService  {
 private final CarDao carDao;
    private List<CarDTO> cars;

     public CarServiceImpl(CarDao carDao) {
        this.carDao = carDao;
    }

<<<<<<< HEAD
    
=======

>>>>>>> 67c5fbc (feat: adiciona Bootstrap para estilo e corrige bug no fluxo de edição)
   @Override
    public CarDTO save(CarDTO carDTO) {
        carDao.save(carDTO);
        return carDTO;
    }

<<<<<<< HEAD
 
=======

>>>>>>> 67c5fbc (feat: adiciona Bootstrap para estilo e corrige bug no fluxo de edição)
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