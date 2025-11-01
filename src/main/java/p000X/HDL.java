package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HDL implements Runnable {
    public static final String __redex_internal_original_name = "NotesLoader$initNoteDeletionSubscription$runnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;

    public HDL(FbUserSession fbUserSession, C273418w c273418w) {
        this.A00 = fbUserSession;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32722Fa7 c32722Fa7 = (C32722Fa7) C273418w.A0D(this.A01);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C85253y2(C31535EoM.class, "NoteDeletion_Subscription", "xfb_fb_msgr_note_deletion_subscribe", 1551922172, 675322526L, 675322526L));
        LAK lak = (LAK) C273418w.A0D(c32722Fa7.A03);
        C24750yX.A0F(c84793wtA0F);
        c32722Fa7.A00 = lak.A01(c84793wtA0F, null, new H8D(c32722Fa7, 5), C273418w.A0E(c32722Fa7.A01));
    }
}
