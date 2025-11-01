package p000X;

import android.net.Uri;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.musicpicker.models.MusicBeatModel;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes11.dex */
public final class TLT {
    public static final void A00(EnumC56807SWp enumC56807SWp, TLS tls, String str, List list, int i) {
        int i2;
        if (enumC56807SWp != null) {
            if (enumC56807SWp == EnumC56807SWp.PARENTAL_WARNING_TYPE && str.equals("Explicit")) {
                tls.A0Z = true;
            }
            if (enumC56807SWp != EnumC56807SWp.HIGHLIGHT_TIME_IN_MS || (i2 = (int) Float.parseFloat(str)) >= i) {
                return;
            }
            list.add(Integer.valueOf(i2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TG8 A01(C58462jc c58462jc) throws C56841SYe {
        C56540SDe c56540SDe;
        String strA0k;
        String strA0n;
        String strA0n2;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 768356679, 1819070375);
        if (ht4A0J == null || (c56540SDe = (C56540SDe) ht4A0J.A0K(-971506358, C56540SDe.class, 1472912694)) == null) {
            throw new C56841SYe("audioAsset is null");
        }
        HT4 ht4A0J2 = C18N.A0J(c56540SDe, SDL.class, 1258734948, -1324746485);
        if (ht4A0J2 == null) {
            throw new C56841SYe("displayArtist is null");
        }
        HT4 ht4A0J3 = C18N.A0J(c56540SDe, SDR.class, 1601454640, -1688457133);
        PgT pgT = ht4A0J3 != null ? (PgT) ht4A0J3.A0h(PgT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 837971229) : null;
        if (c56540SDe.A0x().isEmpty()) {
            throw new C56841SYe("progressiveDownload is empty");
        }
        String strA0o = ((HT4) c56540SDe.A0x().get(0)).A0o();
        if (strA0o == null) {
            throw new C56841SYe("downloadUrl is null");
        }
        TLS tls = new TLS();
        String strA0k2 = ht4A0J2.A0k();
        if (strA0k2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        tls.A0L = strA0k2;
        tls.A0M = c56540SDe.A0t(1128191036);
        Uri uriA04 = C0C4.A04(strA0o);
        if (uriA04 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        tls.A08 = uriA04;
        String strA0m = c56540SDe.A0m();
        if (strA0m == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        tls.A0N = strA0m;
        HT4 ht4 = (HT4) c56540SDe.A0Q(SDT.class, -1998309595);
        if (ht4 == null || (strA0k = ht4.A0k()) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        tls.A0U = strA0k;
        tls.A09 = pgT;
        tls.A0B = (MJ2) c56540SDe.A0h(MJ2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 945421114);
        tls.A00 = (float) ((TreeJNI) c56540SDe.A0x().get(0)).getDoubleValue(-1245408747);
        tls.A01 = c56540SDe.getIntValue(55068821);
        HT4 ht4A0J4 = C18N.A0J(c56540SDe, SDJ.class, -58807444, 1211547125);
        if (ht4A0J4 != null && (strA0n2 = ht4A0J4.A0n()) != null) {
            tls.A07 = C0C4.A04(strA0n2);
        }
        HT4 ht4A0J5 = C18N.A0J(c56540SDe, SDK.class, -386955096, 819494256);
        if (ht4A0J5 != null && (strA0n = ht4A0J5.A0n()) != null) {
            tls.A06 = C0C4.A04(strA0n);
        }
        SDN sdnA0w = c56540SDe.A0w();
        tls.A0Q = sdnA0w != null ? sdnA0w.A0t(752641086) : null;
        SDN sdnA0w2 = c56540SDe.A0w();
        tls.A0P = sdnA0w2 != null ? sdnA0w2.A0m() : null;
        SDN sdnA0w3 = c56540SDe.A0w();
        tls.A05 = sdnA0w3 != null ? sdnA0w3.getIntValue(1106770299) : -1;
        SDN sdnA0w4 = c56540SDe.A0w();
        tls.A04 = sdnA0w4 != null ? sdnA0w4.getIntValue(-557632268) : -1;
        ImmutableList immutableListA0Z = c56540SDe.A0Z(-1284319839);
        C24750yX.A0C(immutableListA0Z);
        tls.A0E = immutableListA0Z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ImmutableList immutableListA0c = c56540SDe.A0c(3552281, SDS.class, -1588364454);
        C24750yX.A0C(immutableListA0c);
        C4GG c4ggA0e = C18N.A0e(immutableListA0c);
        while (c4ggA0e.hasNext()) {
            HT4 ht42 = (HT4) c4ggA0e.next();
            String strA0l = ht42.A0l();
            if (strA0l != null && strA0l.length() != 0) {
                try {
                    A00((EnumC56807SWp) ht42.A0g(EnumC56807SWp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), tls, strA0l, arrayListA0t, c56540SDe.getIntValue(55068821));
                } catch (NumberFormatException e) {
                    AbstractC19000nL.A04("MusicPickerGraphQLHelper", "Failed to parse tag metadata", e);
                }
            }
        }
        if (!arrayListA0t.isEmpty()) {
            Object obj = arrayListA0t.get(0);
            C24750yX.A0C(obj);
            tls.A03 = AnonymousClass001.A01(obj);
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
        tls.A0D = immutableListCopyOf;
        C2N6.A07(immutableListCopyOf, AbstractC44809L6o.A00(97));
        TreeJNI treeJNIA0L = c56540SDe.A0L(-1087772684, SDM.class, 218514381);
        if (treeJNIA0L != null) {
            tls.A0Y = treeJNIA0L.getBooleanValue(-733902135);
        }
        HT4 ht4A0J6 = C18N.A0J(c56540SDe, SDQ.class, -931478378, 821898647);
        if (ht4A0J6 != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList immutableListA0c2 = ht4A0J6.A0c(93610877, SDP.class, -414455768);
            C24750yX.A0C(immutableListA0c2);
            C4GG c4ggA0e2 = C18N.A0e(immutableListA0c2);
            while (c4ggA0e2.hasNext()) {
                TreeJNI treeJNI = (TreeJNI) c4ggA0e2.next();
                builder.add((Object) new MusicBeatModel(treeJNI.getBooleanValue(692480717), treeJNI.getBooleanValue(-524924050), treeJNI.getBooleanValue(-427941044), treeJNI.getBooleanValue(-396643588), treeJNI.getIntValue(1126547214)));
            }
            tls.A0F = builder.build();
        }
        return new TG8(tls);
    }
}
