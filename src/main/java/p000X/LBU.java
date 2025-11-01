package p000X;

import android.content.res.AssetManager;
import com.facebook.common.stringformat.StringFormatUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LBU {
    public final C36703Hbq A00;

    public LBU(AssetManager assetManager) throws IOException {
        InputStream inputStreamOpen = assetManager.open("config.json");
        C24750yX.A0C(inputStreamOpen);
        this.A00 = new C36703Hbq("BloksBundleConfigParseTask", new L7R(this, inputStreamOpen, 2));
        C20270pY c20270pY = new C20270pY(new C56252Rz4(this, 33));
        c20270pY.setPriority(5);
        c20270pY.setName("BloksBundleConfigLoaderThread");
        c20270pY.start();
    }

    private final LBY A00(String str, String str2) {
        Map map;
        try {
            map = (Map) this.A00.A00();
        } catch (RuntimeException e) {
            C36703Hbq c36703Hbq = this.A00;
            if (!c36703Hbq.A01()) {
                throw e;
            }
            map = (Map) c36703Hbq.A00();
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s:%s", str, str2);
        C24750yX.A0C(strLocaleSafe);
        return (LBY) map.get(strLocaleSafe);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r0 != null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LBY A01(String str) {
        C1D3 c1d3;
        Locale localeA06;
        C0K4 c0k4 = AbstractC47542Mk8.A00;
        C1D3 c1d32 = (C1D3) c0k4.getValue();
        Locale localeA04 = c1d32 != null ? c1d32.A04() : null;
        if (localeA04 != null && (c1d3 = (C1D3) c0k4.getValue()) != null && (localeA06 = c1d3.A06(localeA04)) != null) {
            String strA02 = AbstractC33061bF.A02(localeA06);
            LBY lbyA00 = A00(str, strA02);
            if (lbyA00 == null) {
                List listA0M = AbstractC18130li.A0M(strA02, new char[]{'_'}, 0);
                if (listA0M.size() > 1) {
                    lbyA00 = A00(str, (String) listA0M.get(0));
                }
            }
            return lbyA00;
        }
        return A00(str, "en_US");
    }
}
