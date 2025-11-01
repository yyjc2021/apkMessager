package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Csw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27337Csw {
    public final Function0 A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ MemoryViewModel A03;
    public final /* synthetic */ D9D A04;
    public final /* synthetic */ MigColorScheme A05;
    public final /* synthetic */ String A06;

    public C27337Csw(Context context, FbUserSession fbUserSession, MemoryViewModel memoryViewModel, D9D d9d, MigColorScheme migColorScheme, String str) {
        this.A02 = fbUserSession;
        this.A03 = memoryViewModel;
        this.A01 = context;
        this.A04 = d9d;
        this.A05 = migColorScheme;
        this.A06 = str;
        this.A00 = C29691Dwk.A01(memoryViewModel, fbUserSession, 27);
    }
}
