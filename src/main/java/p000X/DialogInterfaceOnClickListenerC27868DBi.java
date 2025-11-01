package p000X;

import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.p096ui.consumption.common.C0217x56d17bcc;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.DBi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class DialogInterfaceOnClickListenerC27868DBi implements DialogInterface.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Fragment A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ C0K4 A05;
    public final /* synthetic */ C0K4 A06;
    public final /* synthetic */ Function0 A07;

    public DialogInterfaceOnClickListenerC27868DBi(Context context, Fragment fragment, FbUserSession fbUserSession, C273418w c273418w, C0K4 c0k4, C0K4 c0k42, Function0 function0, long j) {
        this.A02 = fragment;
        this.A01 = context;
        this.A06 = c0k4;
        this.A03 = fbUserSession;
        this.A00 = j;
        this.A07 = function0;
        this.A04 = c273418w;
        this.A05 = c0k42;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.A02);
        Context context = this.A01;
        C0K4 c0k4 = this.A06;
        AbstractC42681u7.A02(null, new C0217x56d17bcc(CoroutineExceptionHandler.Key, context, c0k4), new C29033Dlv(context, this.A03, this.A07, c0k4, this.A04, this.A05, null, 2, this.A00), lifecycleScope, 2);
    }
}
