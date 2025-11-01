package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GLM {
    public ThreadKey A00;
    public FLD A01;
    public ImmutableMap A02;
    public Integer A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public Set A0I = AnonymousClass001.A0x();
    public String A0A = "";

    public static void A00(GLM glm, String str) {
        if (glm.A0I.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(glm.A0I);
        glm.A0I = hashSetA0y;
        hashSetA0y.add(str);
    }

    public void A01(int i) {
        this.A04 = Integer.valueOf(i);
        A00(this, "headerButtonTextResId");
    }

    public void A02(int i) {
        this.A05 = Integer.valueOf(i);
        A00(this, "headerTextResId");
    }

    public void A03(FLD fld) {
        this.A01 = fld;
        C2N6.A07(fld, "entryPoint");
    }
}
