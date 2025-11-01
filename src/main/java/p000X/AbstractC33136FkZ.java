package p000X;

import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.FkZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33136FkZ {
    public static final ExtensionParams A00(LiveLocationParams liveLocationParams) {
        EnumC32436FKd enumC32436FKd = EnumC32436FKd.A03;
        EnumC32538FOo enumC32538FOo = EnumC32538FOo.A0H;
        ThreadKey threadKey = liveLocationParams.A00;
        if (threadKey != null) {
            return EDJ.A02(liveLocationParams, null, enumC32436FKd, enumC32538FOo, threadKey, null, null, -1, C01892.msgr_ic_menu_location_s, 2132024742, false, true, true);
        }
        new LiveLocationParams(null, null);
        throw C0RU.createAndThrow();
    }
}
