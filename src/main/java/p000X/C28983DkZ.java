package p000X;

import com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl", m489f = "AddYoursPromptEditSettingsRepositoryImpl.kt", i = {0, 0, 0}, m490l = {62}, m491m = "editSettings", n = {"this", "notificationsDisabled", "attributionDisabled"}, s = {"L$0", "Z$0", "Z$1"})
/* renamed from: X.DkZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28983DkZ extends C0M7 {
    public Object L$0;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AddYoursPromptEditSettingsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28983DkZ(AddYoursPromptEditSettingsRepositoryImpl addYoursPromptEditSettingsRepositoryImpl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = addYoursPromptEditSettingsRepositoryImpl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(null, null, null, this, false, false);
    }
}
