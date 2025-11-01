package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;

/* renamed from: X.Did, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28902Did implements Runnable {
    public static final String __redex_internal_original_name = "FriendsInboxUnitItemListener$onCloseConnectionNote$1$onSuccess$1";
    public final /* synthetic */ EnumC56827SXp A00;
    public final /* synthetic */ EnumC81683qh A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C2QR A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ C56512ft A05;
    public final /* synthetic */ Note A06;

    public RunnableC28902Did(EnumC56827SXp enumC56827SXp, EnumC81683qh enumC81683qh, C273418w c273418w, C2QR c2qr, ThreadKey threadKey, C56512ft c56512ft, Note note) {
        this.A01 = enumC81683qh;
        this.A06 = note;
        this.A05 = c56512ft;
        this.A03 = c2qr;
        this.A00 = enumC56827SXp;
        this.A04 = threadKey;
        this.A02 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C273418w c273418w = this.A02;
        C81433qH c81433qH = (C81433qH) C273418w.A0D(c273418w);
        EnumC81683qh enumC81683qh = this.A01;
        Note note = this.A06;
        C81433qH.A03(enumC81683qh, note.A0C, c81433qH, Long.valueOf(note.A05), 2, false, true);
        C56512ft c56512ft = this.A05;
        boolean z = c56512ft.A01 != null;
        C2QR c2qr = this.A03;
        B55 b55A00 = AbstractC26554Cfc.A00(this.A04, note, new NoteViewerDataModel(C2QR.A00(enumC81683qh), this.A00, C84p.A00(c56512ft, C51R.A8B, AbstractC70513Li.A01(c2qr.A03, c56512ft)), EnumC51172Oe.A0T, c56512ft.AxD().A02, z), c56512ft.A03, null);
        b55A00.A0K = new E49(11, b55A00, c273418w, c2qr, c56512ft);
        InterfaceC875145m interfaceC875145m = c2qr.A04;
        if (interfaceC875145m.Baj()) {
            AbstractC22352AkD.A19(b55A00, interfaceC875145m, B55.__redex_internal_original_name);
        }
    }
}
