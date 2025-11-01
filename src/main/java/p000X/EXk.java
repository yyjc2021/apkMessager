package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EXk extends C36821iQ {
    public final /* synthetic */ EWJ A00;

    public EXk(EWJ ewj) {
        this.A00 = ewj;
    }

    public final void A00(C36171hI c36171hI) {
        EWJ ewj = this.A00;
        ImmutableList immutableList = ewj.A05;
        if (immutableList == null || !immutableList.equals(c36171hI.A00)) {
            ewj.A05 = c36171hI.A00;
            EOv eOv = ewj.A03;
            C24750yX.A0F(eOv);
            ImmutableList immutableList2 = ewj.A05;
            C32999Fgz c32999Fgz = new C32999Fgz();
            ImmutableList.Builder builder = ImmutableList.builder();
            ImmutableList.Builder builder2 = ImmutableList.builder();
            MontageBucketPreview montageBucketPreview = null;
            if (immutableList2 != null) {
                Iterator<E> it = immutableList2.iterator();
                while (it.hasNext()) {
                    MontageBucketPreview montageBucketPreview2 = (MontageBucketPreview) it.next();
                    if (montageBucketPreview2.A0D) {
                        if (montageBucketPreview != null) {
                            throw AnonymousClass001.A0P("Multiple 'my montage' items found in input list");
                        }
                        montageBucketPreview = montageBucketPreview2;
                    } else if (montageBucketPreview2.A0B) {
                        builder.add((Object) montageBucketPreview2);
                    } else {
                        builder2.add((Object) montageBucketPreview2);
                    }
                }
            }
            c32999Fgz.A00 = montageBucketPreview;
            c32999Fgz.A02 = builder.build();
            c32999Fgz.A01 = builder2.build();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            eOv.A03 = c32999Fgz;
            eOv.A07();
            EWJ.A05(ewj, false);
        }
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        C24750yX.A0G(obj2, 1);
        EWJ.A05(this.A00, false);
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        EWJ.A05(this.A00, false);
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        C36171hI c36171hI = (C36171hI) obj2;
        C24750yX.A0G(c36171hI, 1);
        C0M4 c0m4 = this.A00.A09.A00;
        if (((C1CI) c0m4.get()).A0A()) {
            A00(c36171hI);
        } else {
            ((C1CI) c0m4.get()).A06(new HCJ(c36171hI, this));
        }
    }
}
