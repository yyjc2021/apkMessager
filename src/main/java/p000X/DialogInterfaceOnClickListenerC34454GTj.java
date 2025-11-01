package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.GTj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class DialogInterfaceOnClickListenerC34454GTj implements DialogInterface.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ EnumC28011By A03;
    public final /* synthetic */ ImmutableSet A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public DialogInterfaceOnClickListenerC34454GTj(Context context, FbUserSession fbUserSession, EnumC28011By enumC28011By, ImmutableSet immutableSet, String str, int i, boolean z) {
        this.A02 = fbUserSession;
        this.A03 = enumC28011By;
        this.A04 = immutableSet;
        this.A01 = context;
        this.A06 = z;
        this.A00 = i;
        this.A05 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        FbUserSession fbUserSession = this.A02;
        EnumC680638i enumC680638i = EnumC680638i.DELETE;
        EnumC28011By enumC28011By = this.A03;
        ImmutableSet immutableSet = this.A04;
        C30440ENe.A03(enumC680638i, enumC28011By, immutableSet.size());
        C27497Cw9 c27497Cw9 = (C27497Cw9) AbstractC29061Hl.A06(fbUserSession, 82681);
        Context context = this.A01;
        boolean z = this.A06;
        c27497Cw9.A01(immutableSet, new HLY(context, fbUserSession, enumC28011By, immutableSet, this.A05, this.A00, z));
    }
}
