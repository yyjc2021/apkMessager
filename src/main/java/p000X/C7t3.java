package p000X;

import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;

/* renamed from: X.7t3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7t3 implements InterfaceC163087js {
    @Override // p000X.InterfaceC163087js
    public /* bridge */ /* synthetic */ boolean BZW(InterfaceC164647mX interfaceC164647mX) {
        C190878yk c190878yk;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        C24750yX.A0G(abstractC187088rA, 0);
        if (!(abstractC187088rA instanceof C5W2)) {
            return false;
        }
        NoteMetadata noteMetadata = (NoteMetadata) abstractC187088rA.B09(C5WQ.A00);
        return ((noteMetadata == null || (c190878yk = noteMetadata.A00) == null) ? null : c190878yk.A0D()) == EnumC170697y2.MENTION;
    }
}
