package base;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AbstractAssertion<T extends BasePage> {

    protected static final Logger logger = LoggerFactory.getLogger(AbstractAssertion.class);

    protected T page;

    public T endAssertion() {
        return page;
    }

    public void setPage(T page) {
        this.page = page;
    }
}
