package p000X;

import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public abstract class GPQ {
    public static final ExtensionParams A00;
    public static final ExtensionParams A01;

    static {
        EnumC32436FKd enumC32436FKd = EnumC32436FKd.A03;
        EnumC32538FOo enumC32538FOo = EnumC32538FOo.A0M;
        EnumC34141dR enumC34141dR = EnumC34141dR.A2p;
        A01 = EDJ.A02(null, new ExtensionIconModel(enumC34141dR, -29399), enumC32436FKd, enumC32538FOo, null, null, null, -1, -1, 2132030613, false, true, true);
        A00 = EDJ.A02(null, new ExtensionIconModel(enumC34141dR, -29399), enumC32436FKd, enumC32538FOo, null, null, null, -1, -1, 2132029096, false, true, true);
    }

    @NeverInline
    public static final ExtensionParams A00(EnumC198449Za enumC198449Za, ThreadKey threadKey, String str, String str2) {
        C24750yX.A0G(threadKey, 0);
        C18P.A1I(str, enumC198449Za);
        return EDJ.A04(new PollingInputParams(enumC198449Za, threadKey, null, str, str2, false), A01, threadKey);
    }

    @NeverInline
    public static final ExtensionParams A01(ThreadKey threadKey, PollingInputParams pollingInputParams) {
        return EDJ.A04(pollingInputParams, A01, threadKey);
    }
}
