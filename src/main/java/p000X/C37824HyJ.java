package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.picker.MediaPickerTitleView;
import com.google.common.collect.ImmutableCollection;
import java.util.List;

/* renamed from: X.HyJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37824HyJ extends C36821iQ {
    public final /* synthetic */ J6H A00;

    public C37824HyJ(J6H j6h) {
        this.A00 = j6h;
    }

    @Override // p000X.C36821iQ, p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        MediaPickerTitleView mediaPickerTitleView;
        boolean z;
        C40260J7a c40260J7a;
        ImmutableCollection immutableCollection = (ImmutableCollection) obj2;
        C40730JPz c40730JPz = this.A00.A06;
        if (c40730JPz != null) {
            JXR jxr = c40730JPz.A01;
            FbUserSession fbUserSession = c40730JPz.A00;
            List list = jxr.A0I;
            list.clear();
            list.addAll(immutableCollection);
            if (list.isEmpty() && jxr.A0H.isEmpty()) {
                c40260J7a = jxr.A0C;
                if (c40260J7a == null) {
                    return;
                }
            } else {
                InterfaceC44604KzO interfaceC44604KzO = jxr.A08;
                if (interfaceC44604KzO != null) {
                    interfaceC44604KzO.CzC(fbUserSession, list);
                }
                C40260J7a c40260J7a2 = jxr.A0C;
                if (c40260J7a2 == null) {
                    return;
                }
                ViewOnClickListenerC42199JzI viewOnClickListenerC42199JzI = new ViewOnClickListenerC42199JzI(jxr);
                MediaPickerTitleView mediaPickerTitleView2 = c40260J7a2.A03;
                mediaPickerTitleView2.A04(true);
                mediaPickerTitleView2.setOnClickListener(viewOnClickListenerC42199JzI);
                JM1 jm1 = jxr.A09;
                if (jm1 == null || !jm1.A00.A0B()) {
                    MediaPickerEnvironment mediaPickerEnvironment = jxr.A07;
                    if (!mediaPickerEnvironment.A06 && !mediaPickerEnvironment.A0K) {
                        mediaPickerTitleView = jxr.A0C.A03;
                        z = true;
                        mediaPickerTitleView.A04(z);
                        mediaPickerTitleView.setClickable(z);
                    }
                }
                c40260J7a = jxr.A0C;
            }
            mediaPickerTitleView = c40260J7a.A03;
            z = false;
            mediaPickerTitleView.A04(z);
            mediaPickerTitleView.setClickable(z);
        }
    }
}
