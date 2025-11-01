package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.6TK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6TK {
    public C0X0 A00;
    public InterfaceC187048r6 A01;
    public InterfaceC22325Ajm A02;
    public C6ZV A03;
    public final Context A04;
    public final LayoutInflater A05;
    public final FbUserSession A06;
    public final C6T5 A07;
    public final InterfaceC21998Adv A08;
    public final C6TM A09;
    public final C6TL A0A;
    public final C6TN A0B;

    public C6TK(Context context, FbUserSession fbUserSession, C6T5 c6t5, InterfaceC21998Adv interfaceC21998Adv) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A06 = fbUserSession;
        this.A09 = (C6TM) AbstractC272018e.A05(68234);
        this.A0A = (C6TL) C28231Dh.A01(context, 114696);
        LayoutInflater layoutInflater = (LayoutInflater) C28231Dh.A01(context, 131212);
        this.A07 = c6t5;
        this.A08 = interfaceC21998Adv;
        this.A0B = new C6TN(this);
        this.A04 = context;
        this.A05 = layoutInflater.cloneInContext(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(View view, C6TK c6tk) {
        InterfaceC164317lx interfaceC164317lx = (InterfaceC164317lx) view;
        interfaceC164317lx.D0n(c6tk.A0B);
        InterfaceC187048r6 interfaceC187048r6 = c6tk.A01;
        C24750yX.A0F(interfaceC187048r6);
        interfaceC164317lx.D5T(interfaceC187048r6);
    }
}
