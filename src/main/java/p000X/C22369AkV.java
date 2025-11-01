package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;

/* renamed from: X.AkV */
/* loaded from: classes6.dex */
public final class C22369AkV {
    public static final C22369AkV A00 = new C22369AkV();

    @NeverInline
    public static final int A00() {
        return C272118f.A01(131141) == C02P.A0Q ? 2 : 11;
    }

    public static final void A01(CO7 co7, int i, int i2) {
        A04(co7, null, null, null, null, i, 1, i2, 3);
    }

    @NeverInline
    public static final void A02(CO7 co7, Long l, int i, int i2, int i3) {
        A04(co7, l, null, null, null, i, 1, i2, i3);
    }

    public static final void A03(CO7 co7, Long l, int i, int i2, int i3, int i4) {
        A04(co7, l, null, null, null, i, i2, i3, i4);
    }

    public static final void A04(CO7 co7, Long l, String str, List list, Map map, int i, int i2, int i3, int i4) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), ECE.A00(31));
        if (c62112rgA0A.isSampled()) {
            String strA00 = AbstractC165597oP.A00(16);
            Integer numValueOf = Integer.valueOf(i2);
            c62112rgA0A.A69(strA00, numValueOf);
            Integer numValueOf2 = Integer.valueOf(i);
            c62112rgA0A.A69(TraceFieldType.AdhocEventName, numValueOf2);
            if (l != null) {
                c62112rgA0A.A6X("thread_id", l);
            }
            String strA002 = ECE.A00(76);
            Integer numValueOf3 = Integer.valueOf(i4);
            c62112rgA0A.A69(strA002, numValueOf3);
            c62112rgA0A.A5q(co7, AbstractC93724aA.A00(16));
            String strA003 = ECE.A00(87);
            Integer numValueOf4 = Integer.valueOf(i3);
            c62112rgA0A.A69(strA003, numValueOf4);
            c62112rgA0A.A69("event", numValueOf2);
            c62112rgA0A.A69("parent_surface", numValueOf3);
            c62112rgA0A.A5q(co7, "surface");
            c62112rgA0A.A69("action", numValueOf);
            c62112rgA0A.A69(Property.SYMBOL_Z_ORDER_SOURCE, numValueOf4);
            if (map != null) {
                c62112rgA0A.A6Z("extra", map);
            }
            if (str != null) {
                AbstractC93734aB.A1L(c62112rgA0A, str);
            }
            if (list != null) {
                c62112rgA0A.A7u("recipient_id", list);
            }
            c62112rgA0A.Beo();
        }
    }

    public static final void A05(CO7 co7, Long l, Map map, int i, int i2, int i3) {
        A04(co7, l, null, null, map, i, 1, i2, i3);
    }

    public static final void A06(Long l, int i, int i2, int i3) {
        A04(CO7.A0Y, l, null, null, null, i, 1, i2, i3);
    }

    public static final void A07(Long l, int i, int i2, int i3) {
        A04(CO7.A0M, l, null, null, null, i, 1, i2, i3);
    }

    public static final void A08(Long l, Map map, int i, int i2, int i3) {
        A04(CO7.A0Y, l, null, null, map, i, 1, i2, i3);
    }

    public final void A09(long j, String str) {
        AbstractC22354AkF.A18(CO7.A0F, Long.valueOf(j), C05A.A03(AbstractC93754aD.A1b("entry_point", str)), 105, 60);
    }

    public final void A0A(long j, String str) {
        AbstractC22354AkF.A18(CO7.A0K, Long.valueOf(j), C05A.A03(AbstractC93754aD.A1b("entry_point", str)), 37, 20);
    }

    public final void A0B(long j, String str, String str2) {
        AbstractC22354AkF.A18(CO7.A0F, Long.valueOf(j), C05A.A03(AbstractC22356AkH.A1b("thread_view_source", str2, C18N.A17("entry_point", str))), EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 59);
    }

    public final void A0C(CO7 co7, Long l) {
        A02(co7, l, 12, 9, A00());
    }

    @NeverInline
    public final void A0D(FbUserSession fbUserSession, int i, int i2) {
        C24750yX.A0G(fbUserSession, 0);
        A03(CO7.A0Y, null, i, i2, 66, 3);
    }

    public final void A0E(String str, Long l) {
        C24750yX.A0G(str, 0);
        A08(l, C05A.A03(AbstractC93754aD.A1b("buttonName", str)), 359, 182, 3);
    }

    public final void A0F(String str, Long l) {
        C24750yX.A0G(str, 0);
        A08(l, C05A.A03(AbstractC93754aD.A1b(TraceFieldType.Uri, str)), 358, 181, 3);
    }

    public final void A0G(boolean z, long j) {
        A02(z ? CO7.A0Y : CO7.A0U, Long.valueOf(j), 11, 11, A00());
    }
}
