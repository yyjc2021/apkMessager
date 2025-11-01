package p000X;

import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder.C0142x905338cf;
import com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemviewbinder.FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$1;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.user.model.User;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.Dig, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28905Dig implements Runnable {
    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1";
    public final /* synthetic */ EnumC56827SXp A00;
    public final /* synthetic */ EnumC81683qh A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ C2QR A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ C78453ki A05;
    public final /* synthetic */ Note A06;
    public final /* synthetic */ User A07;

    public RunnableC28905Dig(EnumC56827SXp enumC56827SXp, EnumC81683qh enumC81683qh, C0M4 c0m4, C2QR c2qr, ThreadKey threadKey, C78453ki c78453ki, Note note, User user) {
        this.A02 = c0m4;
        this.A01 = enumC81683qh;
        this.A06 = note;
        this.A05 = c78453ki;
        this.A03 = c2qr;
        this.A00 = enumC56827SXp;
        this.A07 = user;
        this.A04 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0M4 c0m4 = this.A02;
        C81433qH c81433qH = (C81433qH) c0m4.get();
        EnumC81683qh enumC81683qh = this.A01;
        Note note = this.A06;
        C81433qH.A03(enumC81683qh, note.A0C, c81433qH, Long.valueOf(note.A05), 2, false, true);
        C78453ki c78453ki = this.A05;
        boolean z = c78453ki.A06 != null;
        if (AbstractC22359AkK.A1W(note)) {
            C2QR c2qr = this.A03;
            C2QR.A08(c2qr);
            if (C18N.A1X(C1CO.A0A(c2qr.A03), 36320077410877438L)) {
                AbstractC42681u7.A02(null, new C0142x905338cf(CoroutineExceptionHandler.Key), new FriendsInboxUnitItemListener$onFriendNote$1$onSuccess$1$1(this.A00, enumC81683qh, c0m4, c2qr, this.A04, c78453ki, note, null, z), LifecycleOwnerKt.getLifecycleScope(c2qr.A02), 2);
                return;
            }
        }
        C2QR c2qr2 = this.A03;
        EnumC131656Hr enumC131656HrA00 = C2QR.A00(enumC81683qh);
        EnumC56827SXp enumC56827SXp = this.A00;
        EnumC51172Oe enumC51172OeBJY = c78453ki.A08.BJY();
        C24750yX.A0C(enumC51172OeBJY);
        B55 b55A00 = AbstractC26554Cfc.A00(this.A04, note, new NoteViewerDataModel(enumC131656HrA00, enumC56827SXp, C84p.A00(c78453ki, C51R.A8B, AbstractC70513Li.A00(c2qr2.A03, c78453ki)), enumC51172OeBJY, c78453ki.AxD().A02, z), this.A07, null);
        b55A00.A0K = new E49(13, b55A00, c0m4, c2qr2, c78453ki);
        InterfaceC875145m interfaceC875145m = c2qr2.A04;
        if (interfaceC875145m.Baj()) {
            AbstractC22352AkD.A19(b55A00, interfaceC875145m, B55.__redex_internal_original_name);
        }
    }
}
