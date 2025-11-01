package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.Button;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GJ8 {
    public static final int A08 = EnumC32452FKu.values().length;
    public int A00;
    public Context A01;
    public DialogInterface.OnClickListener A02;
    public DialogInterfaceC37358Hog A03;
    public FbUserSession A04;
    public MigColorScheme A05;
    public C33987FzQ A06;
    public ImmutableList A07;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(DialogInterface dialogInterface, GJ8 gj8) {
        boolean z;
        C24750yX.A0K(dialogInterface, "null cannot be cast to non-null type androidx.appcompat.app.AlertDialog");
        Button button = ((DialogInterfaceC37358Hog) dialogInterface).A00.A0K;
        if (button != null) {
            int i = gj8.A00;
            if (i >= 0) {
                z = i < A08;
            }
            button.setEnabled(z);
        }
    }
}
