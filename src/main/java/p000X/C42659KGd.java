package p000X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.KGd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42659KGd implements InterfaceC44533KyF {

    /* renamed from: $t */
    public final int f2416$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C42659KGd(int i, Object obj, Object obj2, Object obj3) {
        this.f2416$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        switch (this.f2416$t) {
            case 0:
                C78333kU.A00.A05("MediaPickerDrawerPlugin", AbstractC165597oP.A00(368), null);
                break;
            case 1:
                break;
            default:
                ((InterfaceC44533KyF) this.A00).onPermissionsCheckCanceled();
                break;
        }
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        switch (this.f2416$t) {
            case 0:
                C78333kU.A00.A03("MediaPickerDrawerPlugin", "Permissions granted");
                C22572Anr c22572Anr = (C22572Anr) this.A02;
                C142506lZ c142506lZ = c22572Anr.A05;
                if (c142506lZ != null) {
                    c142506lZ.Clo();
                }
                C22572Anr.A02((FragmentActivity) this.A00, (FbUserSession) this.A01, c22572Anr);
                break;
            case 1:
                ((View) this.A01).setVisibility(8);
                C37772HxC.A01((C37772HxC) this.A02);
                break;
            default:
                A4V.A01((List) this.A01, true);
                ((InterfaceC44533KyF) this.A00).onPermissionsGranted();
                break;
        }
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        switch (this.f2416$t) {
            case 0:
                C78333kU.A00.A03("MediaPickerDrawerPlugin", "Permissions not granted");
                C22572Anr c22572Anr = (C22572Anr) this.A02;
                C22572Anr.A02((FragmentActivity) this.A00, (FbUserSession) this.A01, c22572Anr);
                C142506lZ c142506lZ = c22572Anr.A05;
                if (c142506lZ != null) {
                    c142506lZ.Clo();
                    return;
                }
                return;
            case 1:
                C37772HxC c37772HxC = (C37772HxC) this.A02;
                A53 a53 = (A53) C273418w.A0D(c37772HxC.A05);
                if (c37772HxC.A00 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                A53.A00(a53, a53.A00, "photo_library_permission_denied");
                return;
            default:
                boolean zA0U = C24750yX.A0U(strArr, strArr2);
                A4V.A01(AbstractC061004r.A0D(strArr), zA0U);
                A4V.A01(AbstractC061004r.A0D(strArr2), zA0U);
                ((InterfaceC44533KyF) this.A00).onPermissionsNotGranted(strArr, strArr2);
                return;
        }
    }
}
