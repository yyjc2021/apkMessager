package p000X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SH6 extends AbstractC36494HVn {

    /* renamed from: $t */
    public final int f3319$t;
    public final Object A00;
    public final Object A01;

    public SH6(Object obj, Object obj2, int i) {
        this.f3319$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC36494HVn, p000X.InterfaceC878547h
    public void Bp1(InterfaceC76573fZ interfaceC76573fZ) {
        switch (this.f3319$t) {
            case 0:
                C24750yX.A0G(interfaceC76573fZ, 0);
                C24750yX.A0G(this.A01, 0);
                interfaceC76573fZ.CqB((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72622807439246501L));
                break;
            case 1:
                C24750yX.A0G(interfaceC76573fZ, 0);
                C25190Brv c25190Brv = (C25190Brv) this.A01;
                c25190Brv.A01.post(new RunnableC28760DgL(interfaceC76573fZ, c25190Brv));
                break;
            default:
                interfaceC76573fZ.CqC();
                break;
        }
    }

    @Override // p000X.AbstractC36494HVn, p000X.InterfaceC878547h
    public void CFZ(C55P c55p) {
        AbstractC56263RzF abstractC56263RzF;
        AbstractC56263RzF[] abstractC56263RzFArr;
        AbstractC56263RzF abstractC56263RzF2;
        List list;
        if (1 - this.f3319$t == 0) {
            C24750yX.A0G(c55p, 0);
            C0NH c0nhA0O = C18P.A0O();
            FbUserSession fbUserSession = ((C25190Brv) this.A01).A02;
            Drawable drawable = (Drawable) this.A00;
            Bitmap bitmapA00 = JBL.A00(null, drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            C18Q.A0W(fbUserSession, bitmapA00, c0nhA0O);
            AbstractC56263RzF[] abstractC56263RzFArr2 = c55p.A05[c55p.A00].A02.A0x;
            if (abstractC56263RzFArr2 == null || 0 >= abstractC56263RzFArr2.length || (abstractC56263RzF = abstractC56263RzFArr2[0]) == null || (abstractC56263RzFArr = abstractC56263RzF.A0x) == null || 0 >= abstractC56263RzFArr.length || (abstractC56263RzF2 = abstractC56263RzFArr[0]) == null) {
                c0nhA0O.DBI("IncallReactionOverlayKeyframesMutator", "keyframe bitmap layer not found");
                return;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                int i = abstractC56263RzF2.A0L;
                if (i < 0) {
                    throw AnonymousClass001.A0L("Not a bitmap layer");
                }
                C58363TBp c58363TBp = c55p.A01;
                if (c58363TBp == null || (list = c58363TBp.A00) == null) {
                    throw AnonymousClass001.A0L("No bitmaps in asset");
                }
                Sf3 sf3 = ((C58364TBq) list.get(i)).A01;
                C58364TBq c58364TBq = new C58364TBq();
                c58364TBq.A01 = sf3;
                c58364TBq.A00 = bitmapA00;
                list.add(c58364TBq);
                abstractC56263RzF2.A0L = AnonymousClass001.A05(list);
            } catch (IllegalArgumentException e) {
                c0nhA0O.softReport("IncallReactionOverlayKeyframesMutator", "failed to update bitmap layer", e);
            }
        }
    }

    @Override // p000X.AbstractC36494HVn, p000X.InterfaceC878547h
    public void onFailure(Throwable th) {
        if (2 - this.f3319$t == 0) {
            ((C0NH) this.A01).softReport("MigNuxSpec", ((CAV) this.A00).A02, th);
        }
    }
}
