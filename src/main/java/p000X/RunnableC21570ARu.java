package p000X;

import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ChangeSavedRepliesModeEvent;

/* renamed from: X.ARu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21570ARu implements Runnable {
    public static final String __redex_internal_original_name = "SavedRepliesContextMenuItem$onClickListener$1$onMenuItemSelected$$inlined$Runnable$1";
    public final /* synthetic */ C21196ACa A00;
    public final /* synthetic */ String A01;

    public RunnableC21570ARu(C21196ACa c21196ACa, String str) {
        this.A00 = c21196ACa;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A03.ARf(new ChangeSavedRepliesModeEvent(new C46118Lqn((Long) null, (String) null, this.A01, (String) null, (String) null), C0RG.A01));
    }
}
