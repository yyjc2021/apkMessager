package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.multifeed.ranking.core.value_model.ClientValueModelHolder;
import com.google.common.base.Enums;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.3rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82193rd {
    public final FbUserSession A00;
    public final ClientValueModelHolder A01;
    public final ImmutableList A02;
    public final Map A03 = new HashMap();
    public final Map A04 = new HashMap();

    public C82193rd(FbUserSession fbUserSession, String str) {
        this.A00 = fbUserSession;
        AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(32960));
        try {
            ClientValueModelHolder clientValueModelHolder = new ClientValueModelHolder(str, "default");
            AbstractC272018e.A0D();
            this.A01 = clientValueModelHolder;
            ImmutableList.Builder builder = new ImmutableList.Builder();
            String[] requiredFeatures = clientValueModelHolder.getRequiredFeatures();
            C24750yX.A0C(requiredFeatures);
            if (C18960nH.A01.BYv(3)) {
                Arrays.toString(requiredFeatures);
            }
            Map map = this.A03;
            map.clear();
            int length = requiredFeatures.length;
            for (int i = 0; i < length; i++) {
                String str2 = requiredFeatures[i];
                map.put(str2, Integer.valueOf(i));
                String upperCase = str2.toUpperCase(Locale.ROOT);
                C24750yX.A0C(upperCase);
                Object objOrNull = Enums.getIfPresent(EnumC36231hP.class, upperCase).orNull();
                if (objOrNull != null) {
                    builder.add(objOrNull);
                }
            }
            this.A02 = builder.build();
            String[] requiredEvents = clientValueModelHolder.getRequiredEvents();
            C24750yX.A0C(requiredEvents);
            if (C18960nH.A01.BYv(3)) {
                Arrays.toString(requiredEvents);
            }
            Map map2 = this.A04;
            map2.clear();
            int length2 = requiredEvents.length;
            for (int i2 = 0; i2 < length2; i2++) {
                map2.put(requiredEvents[i2], Integer.valueOf(i2));
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
