package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.A6m, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class DialogInterfaceOnClickListenerC21086A6m implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ C209349xP A03;
    public final /* synthetic */ C8JM A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ boolean A07;

    public DialogInterfaceOnClickListenerC21086A6m(Context context, FbUserSession fbUserSession, C0M4 c0m4, C209349xP c209349xP, C8JM c8jm, String str, String str2, boolean z) {
        this.A04 = c8jm;
        this.A03 = c209349xP;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = str;
        this.A02 = c0m4;
        this.A06 = str2;
        this.A07 = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C8JM c8jm = this.A04;
        C209349xP c209349xP = this.A03;
        FbUserSession fbUserSession = this.A01;
        String strA09 = ((C40611px) AbstractC165617oR.A0m(c209349xP.A00, fbUserSession, 66479)).A09();
        C8JM.A07(c8jm, "meetup_creator_end_room_chosen", strA09);
        AbstractC165627oS.A1P(C78343kV.A03, "meetup_creator_end_room_chosen", strA09);
        c209349xP.A01(this.A00, new A6h(this.A02, c8jm, this.A05, this.A06, this.A07), fbUserSession);
    }
}
