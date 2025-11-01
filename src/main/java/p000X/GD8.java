package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GD8 {
    public static volatile C33159Fkw A0F;
    public Uri A00;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public Set A0A = AnonymousClass001.A0x();
    public ImmutableList A01 = ImmutableList.m410of();

    public void A00(Integer num) {
        this.A02 = num;
        C2N6.A07(num, "adContextInThreadWarningStatus");
        if (this.A0A.contains("adContextInThreadWarningStatus")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A0A);
        this.A0A = hashSetA0y;
        hashSetA0y.add("adContextInThreadWarningStatus");
    }

    public void A01(String str) {
        Uri uriA04;
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = new C33159Fkw();
                }
            }
        }
        if (str == null || str.length() == 0) {
            uriA04 = null;
        } else {
            uriA04 = null;
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        this.A00 = uriA04;
    }
}
