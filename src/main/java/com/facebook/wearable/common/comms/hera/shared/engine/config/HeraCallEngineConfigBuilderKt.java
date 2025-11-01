package com.facebook.wearable.common.comms.hera.shared.engine.config;

import kotlin.jvm.functions.Function0;
import p000X.C0RQ;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C4D0;
import p000X.EnumC51229Onp;
import p000X.InterfaceC56184RxY;

/* loaded from: classes10.dex */
public abstract class HeraCallEngineConfigBuilderKt {
    public static final HeraCallEngineConfig createDefaultHeraCallEngineConfig(C4D0 c4d0, EnumC51229Onp enumC51229Onp, InterfaceC56184RxY interfaceC56184RxY) {
        C24750yX.A0G(c4d0, 0);
        C18P.A1I(enumC51229Onp, interfaceC56184RxY);
        HeraCallEngineConfigBuilder heraCallEngineConfigBuilder = new HeraCallEngineConfigBuilder();
        heraCallEngineConfigBuilder.setCoroutineScopeFactory(new C03141(c4d0));
        heraCallEngineConfigBuilder.deviceType = enumC51229Onp;
        heraCallEngineConfigBuilder.enableRecorder = false;
        heraCallEngineConfigBuilder.setCallEngineConnectionsFactory(new C03152(interfaceC56184RxY));
        return heraCallEngineConfigBuilder.build();
    }

    public static /* synthetic */ HeraCallEngineConfig createDefaultHeraCallEngineConfig$default(C4D0 c4d0, EnumC51229Onp enumC51229Onp, InterfaceC56184RxY interfaceC56184RxY, int i, Object obj) {
        if ((i & 2) != 0) {
            enumC51229Onp = EnumC51229Onp.DEVICE_TYPE_UNSPECIFIED;
        }
        return createDefaultHeraCallEngineConfig(c4d0, enumC51229Onp, interfaceC56184RxY);
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfigBuilderKt$createDefaultHeraCallEngineConfig$1 */
    public final class C03141 extends C0RQ implements Function0 {
        public final /* synthetic */ C4D0 $scope;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03141(C4D0 c4d0) {
            super(0);
            this.$scope = c4d0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C4D0 invoke() {
            return this.$scope;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return this.$scope;
        }
    }

    /* renamed from: com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfigBuilderKt$createDefaultHeraCallEngineConfig$2 */
    public final class C03152 extends C0RQ implements Function0 {
        public final /* synthetic */ InterfaceC56184RxY $connection;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03152(InterfaceC56184RxY interfaceC56184RxY) {
            super(0);
            this.$connection = interfaceC56184RxY;
        }

        @Override // kotlin.jvm.functions.Function0
        public final InterfaceC56184RxY invoke() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return null;
        }
    }
}
