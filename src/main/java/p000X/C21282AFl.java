package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.net.Uri;

/* renamed from: X.AFl */
/* loaded from: classes5.dex */
public final class C21282AFl implements InterfaceC162707jE {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C186428py A01;
    public final /* synthetic */ C6BA A02;
    public final /* synthetic */ AIB A03;
    public final /* synthetic */ InterfaceC164647mX A04;
    public final /* synthetic */ boolean A05;

    public C21282AFl(C273418w c273418w, C186428py c186428py, C6BA c6ba, AIB aib, InterfaceC164647mX interfaceC164647mX, boolean z) {
        this.A04 = interfaceC164647mX;
        this.A05 = z;
        this.A01 = c186428py;
        this.A03 = aib;
        this.A02 = c6ba;
        this.A00 = c273418w;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0013  */
    @Override // p000X.InterfaceC162707jE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object get() {
        CharSequence charSequenceA00;
        InterfaceC164647mX interfaceC164647mX = this.A04;
        String strAMf = null;
        if (interfaceC164647mX instanceof C5W2) {
            if (this.A05) {
                C186428py c186428py = this.A01;
                if (c186428py != null) {
                    charSequenceA00 = c186428py.A00;
                }
            } else {
                charSequenceA00 = ((C5W2) interfaceC164647mX).A02;
            }
            if (charSequenceA00 != null) {
                strAMf = this.A02.AMf(charSequenceA00);
            }
        } else if (interfaceC164647mX instanceof C113955Wf) {
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
            String str = c113955Wf.A0C;
            int length = str.length();
            charSequenceA00 = str;
            if (length <= 0) {
                AIB aib = this.A03;
                if (AIB.A00(c113955Wf)) {
                    InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
                    C24750yX.A0K(interfaceC1519178w, AbstractC93724aA.A00(3));
                    Uri uriA00 = aib.A02.A00(((C130906Du) interfaceC1519178w).A00);
                    if (uriA00 != null) {
                        charSequenceA00 = uriA00.toString();
                    }
                } else {
                    charSequenceA00 = C83s.A00(c113955Wf);
                }
                if (charSequenceA00 != null) {
                }
            } else if (charSequenceA00 != null) {
            }
        } else {
            C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C1298569k.A00);
            if (c186288pkA0U != null) {
                charSequenceA00 = (CharSequence) c186288pkA0U.A00;
                if (charSequenceA00 != null) {
                }
            }
        }
        ClipboardManager clipboardManager = (ClipboardManager) C273418w.A0D(this.A00);
        if (strAMf == null) {
            strAMf = "";
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText("message_content", strAMf));
        return C0Es.A00;
    }
}
