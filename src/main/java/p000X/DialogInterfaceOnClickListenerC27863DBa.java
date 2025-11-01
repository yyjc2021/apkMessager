package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;

/* renamed from: X.DBa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC27863DBa implements DialogInterface.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ Community A03;
    public final /* synthetic */ C27593CyE A04;
    public final /* synthetic */ boolean A05;

    public DialogInterfaceOnClickListenerC27863DBa(Context context, FbUserSession fbUserSession, Community community, C27593CyE c27593CyE, long j, boolean z) {
        this.A04 = c27593CyE;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A03 = community;
        this.A00 = j;
        this.A05 = z;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws NumberFormatException {
        int i2;
        C27593CyE c27593CyE = this.A04;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A01;
        Community community = this.A03;
        long j = this.A00;
        boolean z = this.A05;
        DL3 dl3 = new DL3(c27593CyE);
        C48253My5 c48253My5 = (C48253My5) AbstractC272018e.A05(82422);
        EnumC50842Md enumC50842Md = community.A0M;
        if (enumC50842Md == EnumC50842Md.A05 || enumC50842Md == EnumC50842Md.A03 || community.A07 > 1) {
            i2 = 2132024663;
            if (z) {
                i2 = 2132024664;
            }
        } else {
            i2 = z ? 2132021565 : 2132021564;
            c27593CyE.A03 = true;
        }
        c48253My5.A00(context, fbUserSession, dl3, i2, j);
    }
}
