package p000X;

import com.facebook.messaging.contactstab.plugins.loader.montage.ContactsTabMontageLoader;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* renamed from: X.EDq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30219EDq implements U9Y {

    /* renamed from: $t */
    public final int f1627$t;
    public final Object A00;

    public C30219EDq(Object obj, int i) {
        this.f1627$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U9Y
    public void CFm(AnonymousClass644 anonymousClass644) {
        HashMap map;
        EMP emp;
        switch (this.f1627$t) {
            case 0:
                C24750yX.A0G(anonymousClass644, 0);
                C30224EDv c30224EDv = (C30224EDv) this.A00;
                int iA04 = AbstractC22359AkK.A04(anonymousClass644.A00.A00);
                EDV edv = new EDV(c30224EDv.A00);
                edv.A07 = anonymousClass644;
                EDV.A00(edv, "montageListResult");
                edv.A03 = iA04 == 0 ? EDW.A03 : EDW.A02;
                EDU eduA00 = EDU.A00(edv, "montageLoaderState");
                c30224EDv.A00 = eduA00;
                c30224EDv.A03.CQY(eduA00);
                return;
            case 1:
                C24750yX.A0G(anonymousClass644, 0);
                ContactsTabMontageLoader contactsTabMontageLoader = (ContactsTabMontageLoader) this.A00;
                int iA042 = AbstractC22359AkK.A04(anonymousClass644.A00.A00);
                EDV edv2 = new EDV(contactsTabMontageLoader.A06);
                edv2.A07 = anonymousClass644;
                EDV.A00(edv2, "montageListResult");
                edv2.A03 = iA042 == 0 ? EDW.A03 : EDW.A02;
                contactsTabMontageLoader.A06 = EDU.A00(edv2, "montageLoaderState");
                contactsTabMontageLoader.A09 = anonymousClass644;
                EDW edw = iA042 == 0 ? EDW.A03 : EDW.A02;
                contactsTabMontageLoader.A07 = edw;
                C33746Fuv c33746Fuv = contactsTabMontageLoader.A08;
                EDV edv3 = c33746Fuv.A00.A04;
                edv3.A07 = anonymousClass644;
                EDV.A00(edv3, "montageListResult");
                edv3.A03 = edw;
                EDV.A00(edv3, "montageLoaderState");
                GL5 gl5 = c33746Fuv.A00;
                InterfaceC36283HMj interfaceC36283HMj = gl5.A00;
                if (interfaceC36283HMj == null) {
                    C24750yX.A0O("callback");
                    throw C0RU.createAndThrow();
                }
                interfaceC36283HMj.CQY(new EDU(gl5.A04));
                C27306CsM c27306CsM = (C27306CsM) C273418w.A0D(contactsTabMontageLoader.A03);
                if (C27306CsM.A00(c27306CsM).isMarkerOn(5513647)) {
                    c27306CsM.A04.set(true);
                    C27306CsM.A00(c27306CsM).markerPoint(5513647, "montage_fetch_end", C273418w.A01(c27306CsM.A02) - c27306CsM.A00, TimeUnit.MILLISECONDS);
                    return;
                }
                return;
            case 2:
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG it = anonymousClass644.A00.A00.iterator();
                while (it.hasNext()) {
                    MontageBucketPreview montageBucketPreview = (MontageBucketPreview) it.next();
                    if (montageBucketPreview.A03.A00 != ((MontageViewerFragment) this.A00).A0Z.longValue() && !montageBucketPreview.A0D) {
                        montageBucketPreview.A06.A04();
                        builderA0x.add((Object) montageBucketPreview);
                    }
                }
                ImmutableList immutableListBuild = builderA0x.build();
                if (immutableListBuild.isEmpty()) {
                    return;
                }
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A00;
                if (montageViewerFragment.A0M != null) {
                    if (!montageViewerFragment.A0m && !montageViewerFragment.A0i) {
                        MontageViewerFragment.A0P(montageViewerFragment);
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C4GG it2 = immutableListBuild.iterator();
                    while (it2.hasNext()) {
                        C18N.A1R(arrayListA0t, ((MontageBucketPreview) it2.next()).A03.A00);
                    }
                    montageViewerFragment.A0M.A0D(arrayListA0t);
                    montageViewerFragment.A0r = false;
                    FGB fgb = montageViewerFragment.A0I;
                    if (fgb != null) {
                        fgb.A06();
                    }
                    F1Y f1y = montageViewerFragment.A0H;
                    if (f1y != null) {
                        f1y.A1h(immutableListBuild);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                C24750yX.A0G(anonymousClass644, 0);
                ImmutableList immutableListM410of = anonymousClass644.A00.A00;
                if (immutableListM410of == null) {
                    immutableListM410of = ImmutableList.m410of();
                }
                C0WC c0wc = ((CV6) this.A00).A04;
                C24750yX.A0F(immutableListM410of);
                c0wc.D60(new BTN(immutableListM410of, 13, false));
                return;
            default:
                C24750yX.A0G(anonymousClass644, 0);
                ImmutableList immutableList = anonymousClass644.A00.A00;
                C30229EEa c30229EEa = (C30229EEa) this.A00;
                HashMap mapA0w = c30229EEa.A0h;
                if (mapA0w == null) {
                    mapA0w = AnonymousClass001.A0w();
                }
                c30229EEa.A0h = mapA0w;
                if (c30229EEa.getContext() == null || (map = c30229EEa.A0h) == null) {
                    return;
                }
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) c4ggA0e.next();
                    map.put(montageBucketPreview2.A06, montageBucketPreview2);
                }
                HashMap map2 = c30229EEa.A1G;
                Iterator itA0t = C18O.A0t(map2);
                while (itA0t.hasNext()) {
                    Object objA0o = C18N.A0o(itA0t);
                    if (map2.get(objA0o) != null && (emp = (EMP) map2.get(objA0o)) != null) {
                        emp.A0E = map;
                    }
                }
                c30229EEa.A1a().A00.A0D();
                HashMap map3 = c30229EEa.A1H;
                Iterator itA0t2 = C18O.A0t(map3);
                while (itA0t2.hasNext()) {
                    C35347GqU c35347GqU = (C35347GqU) map3.get(C18N.A0o(itA0t2));
                    if (c35347GqU != null) {
                        c35347GqU.A01 = map;
                    }
                }
                HSX hsxA1Z = c30229EEa.A1Z();
                if (hsxA1Z != null) {
                    hsxA1Z.Ckc();
                    return;
                }
                return;
        }
    }

    @Override // p000X.U9Y
    public void CFo(AnonymousClass644 anonymousClass644) {
    }
}
