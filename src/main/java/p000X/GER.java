package p000X;

import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;

/* loaded from: classes7.dex */
public abstract class GER {
    public static final int A00(FN9 fn9) {
        AbstractC33018Fhw abstractC33018Fhw = AbstractC33018Fhw.$redex_init_class;
        switch (fn9.ordinal()) {
            case 0:
                return 9;
            case 2:
            case 25:
                return 1;
            case 7:
                return 3;
            case 8:
                return 7;
            case 9:
            case 12:
                return 4;
            case 13:
                return 13;
            case 26:
                return 15;
            case 27:
                return 16;
            case 28:
                return 17;
            default:
                return 8;
        }
    }

    public static final EnumC32522FNy A01(DataSourceIdentifier dataSourceIdentifier) {
        if (dataSourceIdentifier == null) {
            return null;
        }
        String strAxF = dataSourceIdentifier.AxF();
        if (AbstractC18130li.A0V(strAxF, "dsq1", false)) {
            return EnumC32522FNy.SERVER_DSQ1;
        }
        if (AbstractC18130li.A0V(strAxF, "dsq2", false)) {
            return EnumC32522FNy.SERVER_DSQ2;
        }
        if (AbstractC18130li.A0V(strAxF, "server", false)) {
            return EnumC32522FNy.SERVER;
        }
        if (dataSourceIdentifier instanceof ClientDataSourceIdentifier) {
            return EnumC32522FNy.LOCAL;
        }
        return null;
    }
}
