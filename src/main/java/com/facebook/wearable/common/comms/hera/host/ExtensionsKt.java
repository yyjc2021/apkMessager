package com.facebook.wearable.common.comms.hera.host;

import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0M7;
import p000X.C24750yX;
import p000X.InterfaceC09350Kg;

/* loaded from: classes10.dex */
public abstract class ExtensionsKt {

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.host.ExtensionsKt", m489f = "Extensions.kt", i = {0}, m490l = {9}, m491m = "dispatchTo", n = {"$this$dispatchTo"}, s = {"L$0"})
    /* renamed from: com.facebook.wearable.common.comms.hera.host.ExtensionsKt$dispatchTo$1 */
    public final class C02671 extends C0M7 {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C02671(InterfaceC09350Kg interfaceC09350Kg) {
            super(interfaceC09350Kg);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExtensionsKt.dispatchTo(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object dispatchTo(Any any, IHeraHost iHeraHost, InterfaceC09350Kg interfaceC09350Kg) {
        C02671 c02671;
        if (interfaceC09350Kg instanceof C02671) {
            c02671 = (C02671) interfaceC09350Kg;
            int i = c02671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02671.label = i - Integer.MIN_VALUE;
            } else {
                c02671 = new C02671(interfaceC09350Kg);
            }
        }
        Object obj = c02671.result;
        Object obj2 = C0AY.A02;
        int i2 = c02671.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj3 = c02671.L$0;
            C0AX.A01(obj);
            return obj3;
        }
        C0AX.A01(obj);
        C24750yX.A0K(any, AnonymousClass000.A00(76));
        c02671.L$0 = any;
        c02671.label = 1;
        return iHeraHost.dispatchToStore(any, c02671) == obj2 ? obj2 : any;
    }
}
