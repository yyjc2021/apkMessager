package p000X;

import com.facebook.p116ui.emoji.model.EmojiSet;
import java.util.List;

/* loaded from: classes5.dex */
public final class ALD implements HOX {

    /* renamed from: $t */
    public final int f818$t;
    public final Object A00;

    public ALD(Object obj, int i) {
        this.f818$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HOX
    public final void C5B(List list) {
        switch (this.f818$t) {
            case 0:
                ((C2JG) this.A00).A03(AbstractC93734aB.A0y(new EmojiSet(new EmojiSet.Metadata(EnumC681738u.A08, list), 0, 0, 2132032665)));
                break;
            case 1:
                ((AbstractC62992t9) this.A00).set(new C27201CqW(C18N.A0d(list), null));
                break;
            default:
                ((InterfaceC09350Kg) this.A00).resumeWith(list);
                break;
        }
    }
}
