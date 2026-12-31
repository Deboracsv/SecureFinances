package br.com.securefinances.dto;

import br.com.securefinances.model.CategoriaDespesas;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class ResumoDespesasMensalDto {
    private Map<CategoriaDespesas, BigDecimal> despesas = new HashMap<>();

    public ResumoDespesasMensalDto(Map<CategoriaDespesas, BigDecimal> despesas) {
        this.despesas = despesas;
    }

    public Map<CategoriaDespesas, BigDecimal> getDespesas() {
        return despesas;
    }


}
