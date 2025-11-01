package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.photos.service.MediaMessageItem;

/* renamed from: X.AGd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21297AGd implements InterfaceC09450Kv {
    public final /* synthetic */ C7Sa A00;

    public C21297AGd(C7Sa c7Sa) {
        this.A00 = c7Sa;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA00 = C0D8.A00(1066693601);
        C7Sa c7Sa = this.A00;
        C205769pU c205769pU = c7Sa.A04;
        if (c205769pU == null) {
            i = -785461677;
        } else {
            C40995JaQ c40995JaQ = c205769pU.A00.A0I;
            if (c40995JaQ == null) {
                C24750yX.A0O("mediaViewPagerController");
                throw C0RU.createAndThrow();
            }
            MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
            if (mediaMessageItemA03 != null) {
                c7Sa.A06.A00(c7Sa.A01, mediaMessageItemA03);
                i = -775704931;
            }
        }
        C0D8.A01(i, iA00);
    }
}
