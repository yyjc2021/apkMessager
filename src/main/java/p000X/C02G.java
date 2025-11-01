package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.02G */
/* loaded from: classes.dex */
public final class C02G {
    public static C02G A06;
    public static final C02H A07 = new C02H();
    public boolean A00;
    public final BitSet A01 = new BitSet(93);
    public final Set A02 = new HashSet();
    public final String[] A05 = new String[93];
    public final String[] A03 = new String[93];
    public final String[] A04 = new String[93];

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.02G) */
    public static final synchronized String A01(C02G c02g, Integer num, String str) {
        synchronized (c02g) {
            int iA00 = AbstractC066707j.A00(str);
            if (iA00 >= 0) {
                return num.intValue() != 0 ? c02g.A03[iA00] : c02g.A05[iA00];
            }
            return null;
        }
    }

    private final void A02(C0EZ c0ez, Integer num, String str) {
        int iA00;
        if (str == null) {
            iA00 = -1;
        } else {
            iA00 = AbstractC066707j.A00(str);
            if (iA00 < 0) {
                iA00 = -3;
            }
        }
        String str2 = c0ez.A01;
        synchronized (this) {
            C24750yX.A0G(str2, 1);
            C24750yX.A0G(num, 2);
            if (num == C0RG.A01 && AbstractC08190Eb.A00(iA00)) {
                this.A04[iA00] = str2;
            }
        }
        String str3 = c0ez.A00;
        synchronized (this) {
            C24750yX.A0G(str3, 1);
            if (AbstractC08190Eb.A00(iA00)) {
                if (num.intValue() != 0) {
                    this.A03[iA00] = str3;
                } else {
                    this.A05[iA00] = str3;
                }
                if (C18960nH.A01.BYv(3) && iA00 != -2 && iA00 != -1 && iA00 >= 0) {
                    AbstractC066707j.getModuleName(iA00);
                }
            }
        }
        if (num == C0RG.A00) {
            boolean z = c0ez.A03;
            synchronized (this) {
                if (AbstractC08190Eb.A00(iA00)) {
                    this.A01.set(iA00, z);
                    if (C18960nH.A01.BYv(3) && iA00 != -2 && iA00 != -1 && iA00 >= 0) {
                        AbstractC066707j.getModuleName(iA00);
                    }
                }
            }
        }
        if (c0ez.A04) {
            this.A02.add(str);
        }
    }

    public final synchronized boolean A04(String str) {
        synchronized (this) {
            int iA00 = AbstractC066707j.A00(str);
            if (iA00 >= 0) {
                return this.A05[iA00] != null ? this.A01.get(iA00) : false;
            }
            return true;
        }
    }

    public static final String A00() {
        String str;
        String[] strArr = Build.SUPPORTED_ABIS;
        C24750yX.A0D(strArr);
        if (strArr.length == 0 || (str = strArr[0]) == null) {
            throw new RuntimeException("Could not obtain device cpu abi: null");
        }
        return str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final synchronized boolean A03(Context context) throws IOException {
        if (!this.A00) {
            if (C066607i.A00(context)) {
                try {
                    AssetManager assets = context.getAssets();
                    try {
                        InputStream inputStreamOpen = assets.open("app_modules.json");
                        C24750yX.A0C(inputStreamOpen);
                        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStreamOpen, "UTF-8"));
                        try {
                            ?? arrayList = C17700kr.A00;
                            jsonReader.beginObject();
                            ArrayList arrayList2 = null;
                            while (jsonReader.hasNext()) {
                                String strNextName = jsonReader.nextName();
                                if (C24750yX.areEqual(strNextName, "downloadable")) {
                                    new C0EY();
                                    arrayList = new ArrayList();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext() && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                                        Map linkedHashMap = C08540Fu.A00;
                                        jsonReader.beginObject();
                                        Boolean boolValueOf = null;
                                        Boolean boolValueOf2 = null;
                                        String strNextString = null;
                                        String strNextString2 = null;
                                        while (jsonReader.hasNext()) {
                                            String strNextName2 = jsonReader.nextName();
                                            if (strNextName2 != null) {
                                                switch (strNextName2.hashCode()) {
                                                    case 3195150:
                                                        if (strNextName2.equals("hash")) {
                                                            strNextString2 = jsonReader.nextString();
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case 3373707:
                                                        if (strNextName2.equals("name")) {
                                                            strNextString = jsonReader.nextString();
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case 270940796:
                                                        if (strNextName2.equals("disabled")) {
                                                            boolValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case 1385644488:
                                                        if (strNextName2.equals("requires_native")) {
                                                            boolValueOf2 = Boolean.valueOf(jsonReader.nextBoolean());
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case 1500252240:
                                                        if (strNextName2.equals("abi_splits")) {
                                                            linkedHashMap = new LinkedHashMap();
                                                            jsonReader.beginObject();
                                                            while (jsonReader.hasNext()) {
                                                                String strNextName3 = jsonReader.nextName();
                                                                EnumC08180Ea enumC08180Ea = EnumC08180Ea.A04;
                                                                if (C24750yX.areEqual(strNextName3, enumC08180Ea.abi)) {
                                                                    linkedHashMap.put(enumC08180Ea, jsonReader.nextString());
                                                                } else {
                                                                    EnumC08180Ea enumC08180Ea2 = EnumC08180Ea.A05;
                                                                    if (C24750yX.areEqual(strNextName3, enumC08180Ea2.abi)) {
                                                                        linkedHashMap.put(enumC08180Ea2, jsonReader.nextString());
                                                                    } else {
                                                                        EnumC08180Ea enumC08180Ea3 = EnumC08180Ea.A03;
                                                                        if (C24750yX.areEqual(strNextName3, enumC08180Ea3.abi)) {
                                                                            linkedHashMap.put(enumC08180Ea3, jsonReader.nextString());
                                                                        } else {
                                                                            EnumC08180Ea enumC08180Ea4 = EnumC08180Ea.A02;
                                                                            if (!C24750yX.areEqual(strNextName3, enumC08180Ea4.abi)) {
                                                                                throw AbstractC10760Rg.A06("unknown key ", strNextName3);
                                                                            }
                                                                            linkedHashMap.put(enumC08180Ea4, jsonReader.nextString());
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            jsonReader.endObject();
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                }
                                            }
                                            throw AbstractC10760Rg.A06("unknown key ", strNextName2);
                                        }
                                        jsonReader.endObject();
                                        if (strNextString == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (strNextString2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (boolValueOf == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (boolValueOf2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        arrayList.add(new C0EZ(boolValueOf.booleanValue(), linkedHashMap, strNextString, strNextString2, boolValueOf2.booleanValue()));
                                    }
                                    jsonReader.endArray();
                                } else {
                                    if (!C24750yX.areEqual(strNextName, "built_in")) {
                                        throw AbstractC10760Rg.A06("unknown key ", strNextName);
                                    }
                                    new C0EW();
                                    arrayList2 = new ArrayList();
                                    jsonReader.beginArray();
                                    while (jsonReader.hasNext() && jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                                        jsonReader.beginObject();
                                        String strNextString3 = null;
                                        Boolean boolValueOf3 = null;
                                        while (jsonReader.hasNext()) {
                                            String strNextName4 = jsonReader.nextName();
                                            if (C24750yX.areEqual(strNextName4, "name")) {
                                                strNextString3 = jsonReader.nextString();
                                            } else {
                                                if (!C24750yX.areEqual(strNextName4, "requires_native")) {
                                                    throw AbstractC10760Rg.A06("unknown key ", strNextName4);
                                                }
                                                boolValueOf3 = Boolean.valueOf(jsonReader.nextBoolean());
                                            }
                                        }
                                        jsonReader.endObject();
                                        if (strNextString3 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (boolValueOf3 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        arrayList2.add(new C0EX(strNextString3, boolValueOf3.booleanValue()));
                                    }
                                    jsonReader.endArray();
                                }
                            }
                            jsonReader.endObject();
                            if (arrayList2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayList, 10));
                            if (iA00 < 16) {
                                iA00 = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA00);
                            for (Object obj : arrayList) {
                                linkedHashMap2.put(((C0EZ) obj).A01, obj);
                            }
                            HashSet hashSet = new HashSet();
                            int i = 0;
                            do {
                                hashSet.add(i != -2 ? i == -1 ? "MODULE_NAME_ROOT" : i >= 0 ? AbstractC066707j.getModuleName(i) : "MODULE_NAME_ERROR" : "MODULE_NAME_NON_MODULAR_BUILD");
                                i++;
                            } while (i < 93);
                            String strA00 = A00();
                            for (EnumC08180Ea enumC08180Ea5 : EnumC08180Ea.values()) {
                                if (C24750yX.areEqual(enumC08180Ea5.abi, strA00)) {
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        String str = (String) it.next();
                                        if (AbstractC066707j.A01(str) == C0RG.A0N) {
                                            switch (AbstractC066707j.A00(str)) {
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                case 12:
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 16:
                                                case 17:
                                                case 18:
                                                case 19:
                                                case 20:
                                                    continue;
                                                default:
                                                    C0EZ c0ez = (C0EZ) linkedHashMap2.get(str);
                                                    if (c0ez == null) {
                                                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0k("Module ", str, " is not present in downloadable metadata map"));
                                                    }
                                                    A02(c0ez, C0RG.A00, str);
                                                    String str2 = (String) c0ez.A02.get(enumC08180Ea5);
                                                    if (str2 != null) {
                                                        C0EZ c0ez2 = (C0EZ) linkedHashMap2.get(str2);
                                                        if (c0ez2 == null) {
                                                            throw AnonymousClass001.A0T(AbstractC10760Rg.A12("Module abi split name: ", str2, " for feature module: ", str, " is not present in downloadable metadata map"));
                                                        }
                                                        A02(c0ez2, C0RG.A01, str);
                                                        break;
                                                    } else {
                                                        continue;
                                                    }
                                            }
                                        }
                                    }
                                    Iterator it2 = arrayList2.iterator();
                                    while (it2.hasNext()) {
                                        C0EX c0ex = (C0EX) it2.next();
                                        if (c0ex.A01) {
                                            this.A02.add(c0ex.A00);
                                        }
                                    }
                                    this.A00 = true;
                                }
                            }
                            throw AnonymousClass001.A0T(AbstractC10760Rg.A0H(Build.VERSION.SDK_INT, "Could not parse cpu abi: ", strA00, " for SDK Version: "));
                        } finally {
                            jsonReader.close();
                        }
                    } catch (FileNotFoundException e) {
                        Locale locale = Locale.US;
                        String string = Arrays.toString(assets.list(""));
                        C24750yX.A0C(string);
                        String str3 = String.format(locale, "app_modules.json not found, assets = %s", Arrays.copyOf(new Object[]{string}, 1));
                        C24750yX.A0C(str3);
                        throw new IOException(str3, e);
                    }
                } catch (IOException e2) {
                    C18960nH.A0S("AppModuleMetadataCache", e2, "Error loading downloadable module metadata");
                    return false;
                }
            }
            this.A00 = true;
        }
        return true;
    }
}
