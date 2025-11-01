package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.NrI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49603NrI implements HQ3 {

    /* renamed from: $t */
    public final int f2897$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C49603NrI(C273418w c273418w, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, int i) {
        this.f2897$t = i;
        this.A03 = interfaceC44543KyP;
        this.A01 = c36624HaZ;
        this.A00 = c273418w;
        this.A02 = interfaceC44543KyP2;
    }

    @Override // p000X.HQ3
    public void BtK() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.HQ3
    public void CJw(List list) {
        Object objA03;
        if (this.f2897$t != 0) {
            C24750yX.A0G(list, 0);
            if (list.isEmpty()) {
                return;
            }
            objA03 = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaResource mediaResource = (MediaResource) it.next();
                C44899LBa c44899LBa = C44899LBa.A01;
                C18N.A1L(AbstractC44900LBb.A00(mediaResource.A0G), objA03);
            }
        } else {
            C24750yX.A0G(list, 0);
            if (list.isEmpty()) {
                return;
            }
            C44899LBa c44899LBa2 = C44899LBa.A01;
            objA03 = C24750yX.A03(AbstractC44900LBb.A00(((MediaResource) list.get(0)).A0G));
        }
        C273418w.A0G((C273418w) this.A00);
        InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
        C44871L9k c44871L9k = new C44871L9k(C24750yX.A07(objA03));
        C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
        C18P.A1I(c44871L9k, c36624HaZ);
        AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyP);
    }

    @Override // p000X.HQ3
    public void onError() {
        InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
        if (interfaceC44543KyP != null) {
            C273418w.A0G((C273418w) this.A00);
            C44871L9k c44871L9k = C44871L9k.A01;
            C24750yX.A0D(c44871L9k);
            C36624HaZ c36624HaZ = (C36624HaZ) this.A01;
            C18P.A1I(c44871L9k, c36624HaZ);
            AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyP);
        }
    }
}
