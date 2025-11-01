package p000X;

import android.content.Context;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.GDi */
/* loaded from: classes7.dex */
public final class C34225GDi {
    public static WeakReference A07;
    public Context A00;
    public C273418w A01;
    public String A02;
    public String A03;
    public Map A04;
    public String A05;
    public String A06;

    public static void A00(EVt eVt, C34225GDi c34225GDi) {
        Preconditions.checkNotNull(eVt.A04);
        c34225GDi.A01();
    }

    public final void A01() {
        C47P c47p;
        AbstractC38141kx abstractC38141kxA0E;
        C35291fi c35291fiA08 = ECH.A08(this.A01);
        if (EPS.A00 == null) {
            synchronized (EPS.class) {
                if (EPS.A00 == null) {
                    EPS.A00 = new EPS(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPS.A00, "profile_engagement");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "messenger_contextual_profile");
            abstractC62122riA0G.A09("profile_surface", "messenger");
            abstractC62122riA0G.A09("profile_product_bucket", AbstractC22351AkC.A00(180));
            abstractC62122riA0G.A09("profile_id", this.A06);
            abstractC62122riA0G.A09("profile_event_type", this.A05);
            abstractC62122riA0G.A09("profile_item_type", this.A02);
            abstractC62122riA0G.A09("profile_item_subtype", this.A03);
            if (!this.A04.isEmpty()) {
                WeakReference weakReferenceA1C = A07;
                if (weakReferenceA1C == null || weakReferenceA1C.get() == null) {
                    weakReferenceA1C = AbstractC93734aB.A1C(new C47P());
                    A07 = weakReferenceA1C;
                }
                if (weakReferenceA1C != null && (c47p = (C47P) weakReferenceA1C.get()) != null && (abstractC38141kxA0E = c47p.A0E(this.A04)) != null) {
                    abstractC62122riA0G.A04(abstractC38141kxA0E, "event_metadata");
                }
            }
            abstractC62122riA0G.A03();
        }
    }

    public final void A02(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A04.put(str, str2);
    }

    public final void A03(String str, String str2) {
        this.A05 = str2;
        this.A06 = str;
        this.A04 = AnonymousClass001.A0w();
    }
}
