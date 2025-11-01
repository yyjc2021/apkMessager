package p000X;

import android.util.Base64;

/* renamed from: X.5RB */
/* loaded from: classes4.dex */
public final class C5RB {
    public final C0M4 A01 = AbstractC93744aC.A0G();
    public final C1XE A00 = (C1XE) C272118f.A01(114737);

    public void A00(FLP flp, Exception exc, byte[] bArr, int i, long j) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Queue type: ");
        sbA0k.append(flp.apiString);
        sbA0k.append("\n");
        sbA0k.append("Payload length: ");
        sbA0k.append(bArr.length);
        sbA0k.append("\n");
        sbA0k.append("Offset: ");
        sbA0k.append(i);
        sbA0k.append("\n");
        sbA0k.append("Bytes: ");
        sbA0k.append(new String(Base64.encode(bArr, 0)));
        sbA0k.append("\n");
        AbstractC93744aC.A1Q("Last sequence id: ", "\n", sbA0k, j);
        C18N.A0I(this.A01).softReport("sync_deserialization_error", sbA0k.toString(), exc);
    }
}
