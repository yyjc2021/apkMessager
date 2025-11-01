package p000X;

import android.os.Looper;
import kotlin.jvm.functions.Function0;

/* renamed from: X.015 */
/* loaded from: classes.dex */
public final class AnonymousClass015 extends C0RQ implements Function0 {
    public final /* synthetic */ AnonymousClass014 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass015(AnonymousClass014 anonymousClass014) {
        super(0);
        this.this$0 = anonymousClass014;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        final AnonymousClass014 anonymousClass014 = this.this$0;
        return new InterfaceC12730ah() { // from class: X.0zK
            @Override // p000X.InterfaceC12730ah
            public void Bk7(C12740ai c12740ai) {
                String name;
                String name2;
                long j = c12740ai.A01 - c12740ai.A04;
                AnonymousClass014 anonymousClass0142 = anonymousClass014;
                int i = AnonymousClass014.A02;
                if (j >= anonymousClass0142.A00) {
                    anonymousClass0142.getLogger().writeStandardEntry(4, 68, c12740ai.A03, 0, 0, 0, 0L);
                    int iWriteStandardEntry = anonymousClass0142.getLogger().writeStandardEntry(4, 69, c12740ai.A00, 0, 0, 0, 0L);
                    Class cls = c12740ai.A05;
                    if (cls == null || (name = cls.getName()) == null) {
                        Class cls2 = c12740ai.A06;
                        String name3 = cls2 != null ? cls2.getName() : null;
                        Integer num = c12740ai.A07;
                        if (name3 != null && num != null && AbstractC18130li.A0V(name3, "ActivityThread$H", false)) {
                            int iIntValue = num.intValue();
                            if (iIntValue == 100) {
                                name = "LAUNCH_ACTIVITY";
                            } else if (iIntValue == 101) {
                                name = "PAUSE_ACTIVITY";
                            } else if (iIntValue == 107) {
                                name = "RESUME_ACTIVITY";
                            } else if (iIntValue == 119) {
                                name = "CLEAN_UP_CONTEXT";
                            } else if (iIntValue == 149) {
                                name = "ENTER_ANIMATION_COMPLETE";
                            } else if (iIntValue == 109) {
                                name = "DESTROY_ACTIVITY";
                            } else if (iIntValue == 110) {
                                name = "BIND_APPLICATION";
                            } else if (iIntValue == 121) {
                                name = "BIND_SERVICE";
                            } else if (iIntValue == 122) {
                                name = "UNBIND_SERVICE";
                            } else if (iIntValue == 159) {
                                name = "EXECUTE_TRANSACTION";
                            } else if (iIntValue != 160) {
                                switch (iIntValue) {
                                    case 112:
                                        name = "NEW_INTENT";
                                        break;
                                    case 113:
                                        name = "RECEIVER";
                                        break;
                                    case 114:
                                        name = "CREATE_SERVICE";
                                        break;
                                    case 115:
                                        name = "SERVICE_ARGS";
                                        break;
                                    case 116:
                                        name = "STOP_SERVICE";
                                        break;
                                }
                            } else {
                                name = "RELAUNCH_ACTIVITY";
                            }
                            AnonymousClass014.A00(anonymousClass0142, "msg_callback", name, iWriteStandardEntry);
                        }
                    } else {
                        AnonymousClass014.A00(anonymousClass0142, "msg_callback", name, iWriteStandardEntry);
                    }
                    Class cls3 = c12740ai.A06;
                    if (cls3 != null && (name2 = cls3.getName()) != null) {
                        AnonymousClass014.A00(anonymousClass0142, "msg_handler", name2, iWriteStandardEntry);
                    }
                    Integer num2 = c12740ai.A07;
                    if (num2 != null) {
                        AnonymousClass014.A00(anonymousClass0142, "msg_what", String.valueOf(num2.intValue()), iWriteStandardEntry);
                    }
                    long j2 = c12740ai.A02;
                    if (j2 != 0) {
                        long j3 = c12740ai.A04 - j2;
                        if (j3 != 0) {
                            AnonymousClass014.A00(anonymousClass0142, "msg_delay", String.valueOf(j3), iWriteStandardEntry);
                        }
                    }
                }
            }

            @Override // p000X.InterfaceC12730ah
            public boolean D8z() {
                return Looper.getMainLooper() == Looper.myLooper();
            }
        };
    }
}
