package p000X;

import android.app.Activity;
import android.content.DialogInterface;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.photos.service.MediaMessageItem;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class A6a implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f706$t;
    public final Object A00;

    public A6a(Object obj, int i) {
        this.f706$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Function1 function1;
        boolean z;
        String strAyR;
        switch (this.f706$t) {
            case 0:
                function1 = (Function1) this.A00;
                z = true;
                break;
            case 1:
                function1 = (Function1) this.A00;
                z = false;
                break;
            case 2:
                dialogInterface.dismiss();
                C205749pS c205749pS = ((C145166q5) this.A00).A00;
                if (c205749pS != null) {
                    C273418w.A0G(c205749pS.A00.A1B);
                    C145166q5.A03 = true;
                    C145166q5.A02 = false;
                    return;
                }
                return;
            case 3:
                dialogInterface.dismiss();
                C205749pS c205749pS2 = ((C145166q5) this.A00).A00;
                if (c205749pS2 != null) {
                    MediaViewFragment mediaViewFragment = c205749pS2.A00;
                    C40995JaQ c40995JaQ = mediaViewFragment.A0I;
                    if (c40995JaQ == null) {
                        C24750yX.A0O("mediaViewPagerController");
                        throw C0RU.createAndThrow();
                    }
                    MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
                    C273418w.A0G(mediaViewFragment.A1B);
                    C145166q5.A03 = true;
                    C145166q5.A02 = true;
                    if (mediaMessageItemA03 == null || (strAyR = mediaMessageItemA03.AyR()) == null) {
                        return;
                    }
                    MediaViewFragment.A0P(mediaViewFragment, strAyR, true);
                    return;
                }
                return;
            case 4:
                dialogInterface.dismiss();
                return;
            case 5:
                Object obj = ((C8G2) this.A00).A0L;
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                ((Activity) obj).setShowWhenLocked(false);
                return;
            default:
                ((C208779w0) C273418w.A0D(((C77u) this.A00).A03)).A00(C9ZZ.DISMISS_BUTTON_CLICK);
                return;
        }
        AbstractC165617oR.A1Z(function1, z);
    }
}
