package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.editing.TextStylesLayout;

/* renamed from: X.Jze, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42221Jze implements View.OnClickListener {
    public final FbUserSession A00;
    public final /* synthetic */ KDG A01;

    public ViewOnClickListenerC42221Jze(FbUserSession fbUserSession, KDG kdg) {
        this.A01 = kdg;
        this.A00 = fbUserSession;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(691728172);
        KDG kdg = this.A01;
        Integer num = kdg.A0D;
        Integer num2 = C0RG.A00;
        if (num == num2) {
            num2 = C0RG.A01;
        }
        kdg.A0D = num2;
        KDG.A01(this.A00, kdg);
        C40634JMc c40634JMc = kdg.A07;
        Integer num3 = kdg.A0D;
        TextStylesLayout textStylesLayout = C41842JqN.A01(c40634JMc.A00).A11.A0p;
        if (textStylesLayout != null) {
            textStylesLayout.A07 = num3;
            TextStylesLayout.A02(textStylesLayout);
        }
        C0DX.A0B(378998123, iA05);
    }
}
