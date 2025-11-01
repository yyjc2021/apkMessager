package p000X;

import android.text.TextUtils;
import com.google.common.base.Preconditions;
import java.util.Calendar;
import java.util.Collections;
import java.util.Map;
import java.util.Random;

/* loaded from: classes9.dex */
public abstract class Lw3 extends MUS {
    public AbstractC46307Lvz A00;
    public Random A01;

    public static boolean A00(AbstractC46307Lvz abstractC46307Lvz, Random random, int i) {
        int i2;
        int i3;
        int i4;
        return i > 0 && (abstractC46307Lvz.A03 || (i2 = abstractC46307Lvz.A01) < 0 || (i3 = abstractC46307Lvz.A00) < 0 || (i4 = Calendar.getInstance().get(11)) < i2 || i4 > i3) && random.nextInt(i) == 0;
    }

    public MVF A01(Integer num, String str, String str2, String str3, byte[] bArr) {
        long j = this.A00.A02 * 1000;
        String strA0Z = AbstractC10760Rg.A0Z(str2, (str3 == null || TextUtils.isEmpty(str3)) ? "" : AbstractC10760Rg.A0Z("?_nc_spsid=", str3));
        Map mapSingletonMap = Collections.singletonMap("FB-Sonar-Prober-Type", "bandwidth");
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(strA0Z);
        if (num == C0RG.A01) {
            Preconditions.checkNotNull(bArr);
        }
        MVF mvf = new MVF();
        mvf.A00 = j;
        mvf.A01 = num;
        mvf.A02 = str;
        if (bArr == null) {
            bArr = new byte[0];
        }
        mvf.A05 = bArr;
        if (mapSingletonMap == null) {
            mapSingletonMap = AnonymousClass001.A0w();
        }
        mvf.A04 = mapSingletonMap;
        mvf.A03 = AbstractC10760Rg.A0x("https://", str, "/", strA0Z);
        return mvf;
    }
}
