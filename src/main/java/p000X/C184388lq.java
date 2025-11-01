package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8lq */
/* loaded from: classes5.dex */
public final class C184388lq implements InterfaceC22120Ag2 {
    @Override // p000X.InterfaceC22120Ag2
    @NeverInline
    public String ALs(C184128lO c184128lO) {
        String str;
        C24750yX.A0G(c184128lO, 0);
        C118265hN c118265hNBG0 = c184128lO.A01.BG0();
        if (c118265hNBG0 == null) {
            str = "xma.getStoryAttachment() returned null.";
        } else {
            String strA0q = c118265hNBG0.A0q();
            if (strA0q != null) {
                return strA0q;
            }
            str = "xmaAttachmentStoryFields.getTitle() returned null.";
        }
        C18960nH.A0E("RTCAdminMsgSnippetCreator", str);
        return "";
    }

    @Override // p000X.InterfaceC22120Ag2
    public boolean D7L() {
        return false;
    }
}
