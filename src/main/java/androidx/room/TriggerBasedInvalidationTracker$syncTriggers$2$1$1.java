package androidx.room;

import dalvik.annotation.optimization.NeverInline;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.EnumC103194s6;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC161867ho;
import p000X.InterfaceC50575Oaq;

@DebugMetadata(m488c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1", m489f = "InvalidationTracker.kt", i = {0, 0, 1, 1}, m490l = {313, 314}, m491m = "invokeSuspend", n = {"$this$forEachIndexed$iv", "index$iv", "$this$forEachIndexed$iv", "index$iv"}, s = {"L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes4.dex */
public final class TriggerBasedInvalidationTracker$syncTriggers$2$1$1 extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC50575Oaq $connection;
    public final /* synthetic */ EnumC103194s6[] $tablesToSync;
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public TriggerBasedInvalidationTracker$syncTriggers$2$1$1(InterfaceC50575Oaq interfaceC50575Oaq, TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC09350Kg interfaceC09350Kg, EnumC103194s6[] enumC103194s6Arr) {
        super(2, interfaceC09350Kg);
        this.$tablesToSync = enumC103194s6Arr;
        this.this$0 = triggerBasedInvalidationTracker;
        this.$connection = interfaceC50575Oaq;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        EnumC103194s6[] enumC103194s6Arr = this.$tablesToSync;
        return new TriggerBasedInvalidationTracker$syncTriggers$2$1$1(this.$connection, this.this$0, interfaceC09350Kg, enumC103194s6Arr);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x005c -> B:21:0x005d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0073 -> B:21:0x005d). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC103194s6[] enumC103194s6Arr;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker;
        InterfaceC161867ho interfaceC161867ho;
        int length;
        int i;
        int i2;
        Object objA01;
        C0AY c0ay = C0AY.A02;
        int i3 = this.label;
        if (i3 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            enumC103194s6Arr = this.$tablesToSync;
            triggerBasedInvalidationTracker = this.this$0;
            interfaceC161867ho = this.$connection;
            length = enumC103194s6Arr.length;
            i = 0;
            i2 = 0;
            if (i2 < length) {
            }
        } else {
            if (i3 != 1 && i3 != 2) {
                throw AnonymousClass001.A0N();
            }
            length = this.I$2;
            i2 = this.I$1;
            i = this.I$0;
            interfaceC161867ho = (InterfaceC161867ho) this.L$2;
            triggerBasedInvalidationTracker = (TriggerBasedInvalidationTracker) this.L$1;
            enumC103194s6Arr = (EnumC103194s6[]) this.L$0;
            C0AX.A01(obj);
            i2++;
            if (i2 < length) {
                int i4 = i + 1;
                int iOrdinal = enumC103194s6Arr[i2].ordinal();
                if (iOrdinal == 0) {
                    i = i4;
                } else {
                    if (iOrdinal == 1) {
                        this.L$0 = enumC103194s6Arr;
                        this.L$1 = triggerBasedInvalidationTracker;
                        this.L$2 = interfaceC161867ho;
                        this.I$0 = i4;
                        this.I$1 = i2;
                        this.I$2 = length;
                        this.label = 1;
                        objA01 = TriggerBasedInvalidationTracker.A01(interfaceC161867ho, triggerBasedInvalidationTracker, this, i);
                    } else {
                        if (iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        this.L$0 = enumC103194s6Arr;
                        this.L$1 = triggerBasedInvalidationTracker;
                        this.L$2 = interfaceC161867ho;
                        this.I$0 = i4;
                        this.I$1 = i2;
                        this.I$2 = length;
                        this.label = 2;
                        objA01 = TriggerBasedInvalidationTracker.A02(interfaceC161867ho, triggerBasedInvalidationTracker, this, i);
                    }
                    if (objA01 == c0ay) {
                        return c0ay;
                    }
                    i = i4;
                }
                i2++;
                if (i2 < length) {
                    return C0Es.A00;
                }
            }
        }
    }
}
