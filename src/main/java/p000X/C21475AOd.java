package p000X;

import com.facebook.messaging.composer.writewithai.plugins.entrypoint.WriteWithAiEntryPoint;

/* renamed from: X.AOd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21475AOd implements InterfaceC44492KxZ {
    public final /* synthetic */ WriteWithAiEntryPoint A00;
    public final /* synthetic */ String A01;

    public C21475AOd(WriteWithAiEntryPoint writeWithAiEntryPoint, String str) {
        this.A00 = writeWithAiEntryPoint;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C40345JAo c40345JAo = (C40345JAo) obj;
        C24750yX.A0G(c40345JAo, 0);
        this.A00.A05.CqD(c40345JAo.A04, 0, this.A01.length());
    }
}
