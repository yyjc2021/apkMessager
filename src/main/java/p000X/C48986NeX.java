package p000X;

import java.io.IOException;

/* renamed from: X.NeX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48986NeX implements C4Z7 {
    @Override // p000X.C4Z7
    public void C4Z(IOException iOException) {
        C18960nH.A0Q("InProcessUploadScheduler", iOException, "Failed to upload batch, it will not be retried");
    }

    @Override // p000X.C4Z7
    public void onSuccess() {
    }
}
