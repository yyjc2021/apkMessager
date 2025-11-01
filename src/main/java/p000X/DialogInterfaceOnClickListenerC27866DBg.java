package p000X;

import android.content.DialogInterface;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DBg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC27866DBg implements DialogInterface.OnClickListener {
    public final /* synthetic */ C2ON A00;
    public final /* synthetic */ C27862DAx A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ Function0 A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public DialogInterfaceOnClickListenerC27866DBg(C2ON c2on, C27862DAx c27862DAx, String str, String str2, Function0 function0, boolean z, boolean z2, boolean z3) {
        this.A01 = c27862DAx;
        this.A00 = c2on;
        this.A03 = str;
        this.A02 = str2;
        this.A07 = z;
        this.A06 = z2;
        this.A05 = z3;
        this.A04 = function0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        C27862DAx c27862DAx = this.A01;
        C27862DAx.A06(this.A00, c27862DAx, AbstractC18180ln.A0g(this.A02), "hide_ai_dialog_confirmation_clicked", this.A03, C27862DAx.A04(this.A07, this.A06, this.A05), C05A.A0E());
        this.A04.invoke();
    }
}
