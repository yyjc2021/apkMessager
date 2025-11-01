package com.facebook.expression.effect.avatar;

import com.facebook.privacy.e2ee.EncryptedBlob;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC21063A0r;
import p000X.AbstractC42831uN;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18P;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.expression.effect.avatar.AvatarLoadingProgressManager$runLoaderProgress$1", m489f = "AvatarLoadingProgressManager.kt", i = {0}, m490l = {EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1}, m491m = "invokeSuspend", n = {"$this$async"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class AvatarLoadingProgressManager$runLoaderProgress$1 extends C0NU implements Function2 {
    public final /* synthetic */ int $stepCount;
    public final /* synthetic */ long $stepDelayMs;
    public int I$0;
    public int I$1;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ AbstractC21063A0r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarLoadingProgressManager$runLoaderProgress$1(AbstractC21063A0r abstractC21063A0r, InterfaceC09350Kg interfaceC09350Kg, int i, long j) {
        super(2, interfaceC09350Kg);
        this.$stepCount = i;
        this.this$0 = abstractC21063A0r;
        this.$stepDelayMs = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        AvatarLoadingProgressManager$runLoaderProgress$1 avatarLoadingProgressManager$runLoaderProgress$1 = new AvatarLoadingProgressManager$runLoaderProgress$1(this.this$0, interfaceC09350Kg, this.$stepCount, this.$stepDelayMs);
        avatarLoadingProgressManager$runLoaderProgress$1.L$0 = obj;
        return avatarLoadingProgressManager$runLoaderProgress$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AvatarLoadingProgressManager$runLoaderProgress$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0056  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0044 -> B:25:0x001a). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4D0 c4d0;
        int i;
        long j;
        AbstractC21063A0r abstractC21063A0r;
        int i2;
        C0AY c0ay = C0AY.A02;
        int i3 = this.label;
        if (i3 == 0) {
            C0AX.A01(obj);
            c4d0 = (C4D0) this.L$0;
            i = this.$stepCount;
            j = this.$stepDelayMs;
            abstractC21063A0r = this.this$0;
            i2 = 0;
            if (i2 >= i) {
            }
            return C0Es.A00;
        }
        if (i3 != 1) {
            throw AnonymousClass001.A0N();
        }
        i2 = this.I$1;
        j = this.J$0;
        i = this.I$0;
        abstractC21063A0r = (AbstractC21063A0r) this.L$1;
        c4d0 = (C4D0) this.L$0;
        C0AX.A01(obj);
        AbstractC21063A0r.A01(abstractC21063A0r, new Integer(C18P.A03(abstractC21063A0r.A01) + 1));
        i2++;
        if (i2 >= i) {
            AbstractC21063A0r.A01(this.this$0, null);
        } else if (AbstractC42831uN.A05(c4d0)) {
            this.L$0 = c4d0;
            this.L$1 = abstractC21063A0r;
            this.I$0 = i;
            this.J$0 = j;
            this.I$1 = i2;
            this.label = 1;
            if (AbstractC43451vZ.A01(this, j) == c0ay) {
                return c0ay;
            }
            AbstractC21063A0r.A01(abstractC21063A0r, new Integer(C18P.A03(abstractC21063A0r.A01) + 1));
            i2++;
            if (i2 >= i) {
            }
        }
        return C0Es.A00;
    }
}
