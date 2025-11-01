package p000X;

import android.content.Context;
import com.facebook.common.dextricks.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.N6w */
/* loaded from: classes9.dex */
public abstract class AbstractC48479N6w {
    public static final ConcurrentHashMap A00 = new ConcurrentHashMap();

    public static final HYD A00(Context context, Integer num) throws IOException {
        int iIntValue;
        String str;
        C40830JUh c40830JUh;
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
            if (iIntValue != 0 && iIntValue != 16542 && iIntValue != 16969) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Expected a valid screen template for implementation key: ");
                sbA0k.append(num);
                AbstractC36971HgL.A02("BloksScreenTemplateProvider", AnonymousClass001.A0e(" but none was found. Using the default template instead.", sbA0k));
                iIntValue = 0;
            }
        }
        ConcurrentHashMap concurrentHashMap = A00;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object objPutIfAbsent = concurrentHashMap.get(numValueOf);
        if (objPutIfAbsent == null) {
            if (iIntValue == 0) {
                str = "json/bloks_screen_template.json";
            } else if (iIntValue == 16542) {
                str = "json/bloks_cds_base_screen_template.json";
            } else {
                if (iIntValue != 16969) {
                    throw C18O.A0T("No implementation bound to key: %s", new Object[]{numValueOf});
                }
                str = "json/bloks_screen_template_bottomsheet.json";
            }
            try {
                InputStream inputStreamOpen = context.getAssets().open(str);
                C24750yX.A0C(inputStreamOpen);
                Reader inputStreamReader = new InputStreamReader(inputStreamOpen, AnonymousClass062.A05);
                if (!(inputStreamReader instanceof BufferedReader)) {
                    inputStreamReader = new BufferedReader(inputStreamReader, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                }
                try {
                    String strA00 = AnonymousClass063.A00(inputStreamReader);
                    inputStreamReader.close();
                    C36532HXk c36532HXkA00 = C36532HXk.A00(AbstractC36439HSu.A0g(strA00));
                    C24750yX.A0C(c36532HXkA00);
                    JP0 jp0 = c36532HXkA00.A00;
                    if (jp0 == null || (c40830JUh = jp0.A00) == null) {
                        throw AnonymousClass001.A0L("Screen template must contain a valid BloksResponse");
                    }
                    HYD hydA01 = HYD.A01(null, c40830JUh, null);
                    objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, hydA01);
                    if (objPutIfAbsent == null) {
                        objPutIfAbsent = hydA01;
                    }
                } finally {
                }
            } catch (IOException e) {
                AbstractC36971HgL.A03("MsgBloksScreenTemplateProvider", e);
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Got null screen template for implementation key: ", ". Please make sure to provide a valid screen template!", iIntValue));
            }
        }
        return (HYD) objPutIfAbsent;
    }
}
