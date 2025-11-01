package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import java.util.HashSet;

/* renamed from: X.6RZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RZ implements InterfaceC163167k0 {
    public static final C6RZ A00 = new C6RZ();

    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        Integer numB9x;
        C24750yX.A0G(interfaceC165077nI, 1);
        if (interfaceC165077nI.BA8(i) == null || (numB9x = interfaceC165077nI.B9x(i)) == null || numB9x.intValue() != 2 || interfaceC165077nI.BA1(i) == null) {
            return null;
        }
        C130846Do c130846Do = new C130846Do();
        Uri uriA05 = AbstractC93754aD.A0f().A05(interfaceC165077nI, i);
        if (uriA05 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        String strBA8 = interfaceC165077nI.BA8(i);
        if (strBA8 == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        Integer numBA0 = interfaceC165077nI.BA0(i);
        int iIntValue = numBA0 != null ? numBA0.intValue() : -1;
        Integer numB9z = interfaceC165077nI.B9z(i);
        c130846Do.A00 = new VideoAttachment(uriA05, EnumC55022cq.VIDEO_ATTACHMENT, null, null, strBA8, hashSetA0x, numB9z != null ? numB9z.intValue() : -1, iIntValue, 0L, 0L, false, false, false);
        return c130846Do;
    }
}
