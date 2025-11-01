package p000X;

import com.facebook.profilo.config.ConfigParams;
import java.util.Arrays;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.01e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C054901e implements C0MM {
    public static final C0Mj A00;

    static {
        TimeUnit.HOURS.toSeconds(1L);
        final ConfigParams configParams = new ConfigParams();
        final AbstractC055001g[] abstractC055001gArr = new AbstractC055001g[0];
        A00 = new C0Mj(configParams, abstractC055001gArr) { // from class: X.01h
            public final ConfigParams A00;
            public final AbstractC055001g[] A01;

            @Override // p000X.C0Mj
            public int[] getTraceConfigIdxs(String str, String str2) {
                return Arrays.copyOf(new int[0], 0);
            }

            @Override // p000X.C0Mj
            public long getID() {
                return 0L;
            }

            @Override // p000X.C0Mj
            public int getTraceConfigParamInt(int i, String str) {
                throw AnonymousClass001.A0R("params");
            }

            @Override // p000X.C0Mj
            public String[] getTraceConfigProviders(int i) {
                throw AnonymousClass001.A0R("enabledProviders");
            }

            @Override // p000X.C0Mj
            public int getTraceConfigTriggerParamInt(int i, String str, String str2, String str3) {
                throw AnonymousClass001.A0R("triggers");
            }

            @Override // p000X.C0Mj
            public int optSystemConfigParamInt(String str, int i) {
                TreeMap treeMap = this.A00.intParams;
                Object objValueOf = Integer.valueOf(i);
                if (treeMap != null && treeMap.containsKey(str)) {
                    objValueOf = treeMap.get(str);
                }
                return AnonymousClass001.A01(objValueOf);
            }

            @Override // p000X.C0Mj
            public boolean optTraceConfigParamBool(int i, String str, boolean z) {
                throw AnonymousClass001.A0R("params");
            }

            @Override // p000X.C0Mj
            public int optTraceConfigParamInt(int i, String str, int i2) {
                throw AnonymousClass001.A0R("params");
            }

            @Override // p000X.C0Mj
            public int[] optTraceConfigParamIntList(int i, String str) {
                throw AnonymousClass001.A0R("params");
            }

            @Override // p000X.C0Mj
            public String optTraceConfigParamString(int i, String str, String str2) {
                throw AnonymousClass001.A0R("params");
            }

            @Override // p000X.C0Mj
            public String[] optTraceConfigParamStringList(int i, String str) {
                throw AnonymousClass001.A0R("params");
            }

            @Override // p000X.C0Mj
            public int optTraceConfigTriggerParamInt(int i, String str, String str2, String str3, int i2) {
                throw AnonymousClass001.A0R("triggers");
            }

            {
                this.A00 = configParams;
                this.A01 = abstractC055001gArr;
            }

            @Override // p000X.C0Mj
            public ConfigParams getTraceConfigParams(int i) {
                getTraceConfigParams(i);
                throw null;
            }
        };
    }

    @Override // p000X.C0MM
    public C0Mj Aq0() {
        return A00;
    }
}
