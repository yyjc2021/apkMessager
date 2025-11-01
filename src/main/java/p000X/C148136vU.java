package p000X;

import com.facebook.xapp.messaging.composer.avatar.composertab.event.ActivateAvatarSticker;
import com.facebook.xapp.messaging.composer.emoji.event.ActivateEmoji;
import com.facebook.xapp.messaging.composer.suggested.event.ActivateSuggested;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.6vU */
/* loaded from: classes4.dex */
public final class C148136vU implements InterfaceC30110E8w {
    public int A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C148136vU(boolean z, boolean z2, boolean z3) {
        this.A01 = z;
        this.A03 = z2;
        this.A02 = z3;
    }

    @Override // p000X.InterfaceC30110E8w
    public int AjJ(InterfaceC1518978u interfaceC1518978u) {
        ImmutableList immutableList = ((AnonymousClass704) interfaceC1518978u.AW9(AnonymousClass704.class)).A01;
        C24750yX.A0C(immutableList);
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
        int i = 0;
        if ((this.A01 && anonymousClass705.A03) || this.A03) {
            Iterator<E> it = immutableList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!C24750yX.areEqual(((AnonymousClass700) it.next()).A03.getClass(), ActivateSuggested.class)) {
                    i2++;
                } else if (i2 != -1) {
                    return i2;
                }
            }
        }
        Iterator<E> it2 = immutableList.iterator();
        int i3 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (!C24750yX.areEqual(((AnonymousClass700) it2.next()).A03.getClass(), ActivateEmoji.class)) {
                i3++;
            } else if (i3 != -1) {
                this.A00 = i3;
            }
        }
        if (this.A02) {
            Iterator<E> it3 = immutableList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (!C24750yX.areEqual(((AnonymousClass700) it3.next()).A03.getClass(), ActivateAvatarSticker.class)) {
                    i++;
                } else if (i != -1) {
                    return i;
                }
            }
        }
        return this.A00;
    }
}
