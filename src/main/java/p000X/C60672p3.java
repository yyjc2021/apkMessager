package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.Log;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import redex.C$StoreFenceHelper;

/* renamed from: X.2p3 */
/* loaded from: classes2.dex */
public final class C60672p3 {
    public static final C60612ox A01 = new C60612ox("SplitInstallInfoProvider");
    public final Context A00;

    public C60672p3(Context context) {
        this.A00 = context;
        context.getPackageName();
    }

    public static final HashSet A00(PackageInfo packageInfo) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Iterator it = A01(packageInfo).iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!strA0h.startsWith("config.") && !strA0h.contains(".config.")) {
                hashSetA0x.add(strA0h);
            }
        }
        return hashSetA0x;
    }

    public static final HashSet A01(PackageInfo packageInfo) {
        Bundle bundle = ((PackageItemInfo) packageInfo.applicationInfo).metaData;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (bundle != null) {
            String string = bundle.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                A01.A01("App has no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSetA0x, string.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, -1));
                hashSetA0x.remove("");
                hashSetA0x.remove("base");
            }
        }
        String[] strArr = packageInfo.splitNames;
        C60612ox c60612ox = A01;
        if (strArr == null) {
            c60612ox.A01("No splits are found or app cannot be found in package manager.", new Object[0]);
            return hashSetA0x;
        }
        c60612ox.A01("Adding splits from package manager: %s", Arrays.toString(strArr));
        Collections.addAll(hashSetA0x, strArr);
        return hashSetA0x;
    }

    public final C3CY A02(Bundle bundle) throws XmlPullParserException, Resources.NotFoundException, IOException {
        C60612ox c60612ox;
        Object[] objArr;
        String str;
        String attributeValue;
        String attributeValue2;
        if (bundle == null) {
            c60612ox = A01;
            objArr = new Object[0];
            str = "No metadata found in Context.";
        } else {
            int i = bundle.getInt("com.android.vending.splits");
            if (i != 0) {
                try {
                    XmlResourceParser xml = this.A00.getResources().getXml(i);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    while (xml.next() != 1) {
                        try {
                            if (xml.getEventType() == 2) {
                                if (xml.getName().equals("splits")) {
                                    while (xml.next() != 3) {
                                        if (xml.getEventType() == 2) {
                                            if (xml.getName().equals("module")) {
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 >= xml.getAttributeCount()) {
                                                        break;
                                                    }
                                                    if (xml.getAttributeName(i2).equals("name")) {
                                                        String attributeValue3 = xml.getAttributeValue(i2);
                                                        if (attributeValue3 != null) {
                                                            while (xml.next() != 3) {
                                                                if (xml.getEventType() == 2) {
                                                                    if (xml.getName().equals("language")) {
                                                                        while (xml.next() != 3) {
                                                                            if (xml.getEventType() == 2) {
                                                                                if (xml.getName().equals("entry")) {
                                                                                    int i3 = 0;
                                                                                    while (true) {
                                                                                        if (i3 >= xml.getAttributeCount()) {
                                                                                            attributeValue = null;
                                                                                            break;
                                                                                        }
                                                                                        if (xml.getAttributeName(i3).equals("key")) {
                                                                                            attributeValue = xml.getAttributeValue(i3);
                                                                                            break;
                                                                                        }
                                                                                        i3++;
                                                                                    }
                                                                                    int i4 = 0;
                                                                                    while (true) {
                                                                                        if (i4 >= xml.getAttributeCount()) {
                                                                                            attributeValue2 = null;
                                                                                            break;
                                                                                        }
                                                                                        if (xml.getAttributeName(i4).equals("split")) {
                                                                                            attributeValue2 = xml.getAttributeValue(i4);
                                                                                            break;
                                                                                        }
                                                                                        i4++;
                                                                                    }
                                                                                    int i5 = 1;
                                                                                    while (true) {
                                                                                        int next = xml.next();
                                                                                        if (next == 2) {
                                                                                            i5++;
                                                                                        } else if (next == 3) {
                                                                                            i5--;
                                                                                        } else {
                                                                                            continue;
                                                                                        }
                                                                                        if (i5 == 0) {
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    if (attributeValue != null && attributeValue2 != null) {
                                                                                        if (!mapA0w.containsKey(attributeValue)) {
                                                                                            mapA0w.put(attributeValue, AnonymousClass001.A0w());
                                                                                        }
                                                                                        ((Map) mapA0w.get(attributeValue)).put(attributeValue3, attributeValue2);
                                                                                    }
                                                                                } else {
                                                                                    int i6 = 1;
                                                                                    while (true) {
                                                                                        int next2 = xml.next();
                                                                                        if (next2 == 2) {
                                                                                            i6++;
                                                                                        } else if (next2 == 3) {
                                                                                            i6--;
                                                                                        } else {
                                                                                            continue;
                                                                                        }
                                                                                        if (i6 != 0) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        int i7 = 1;
                                                                        while (true) {
                                                                            int next3 = xml.next();
                                                                            if (next3 == 2) {
                                                                                i7++;
                                                                            } else if (next3 == 3) {
                                                                                i7--;
                                                                            } else {
                                                                                continue;
                                                                            }
                                                                            if (i7 != 0) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        i2++;
                                                    }
                                                }
                                            }
                                            int i8 = 1;
                                            while (true) {
                                                int next4 = xml.next();
                                                if (next4 == 2) {
                                                    i8++;
                                                } else if (next4 == 3) {
                                                    i8--;
                                                } else {
                                                    continue;
                                                }
                                                if (i8 != 0) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    int i9 = 1;
                                    while (true) {
                                        int next5 = xml.next();
                                        if (next5 == 2) {
                                            i9++;
                                        } else if (next5 == 3) {
                                            i9--;
                                        } else {
                                            continue;
                                        }
                                        if (i9 != 0) {
                                        }
                                    }
                                }
                            }
                        } catch (IOException | IllegalStateException | XmlPullParserException e) {
                            Log.e("SplitInstall", "Error while parsing splits.xml", e);
                            c60612ox = A01;
                            objArr = new Object[0];
                            str = "Can't parse languages metadata.";
                        }
                    }
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    Iterator itA10 = AnonymousClass001.A10(mapA0w);
                    while (itA10.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                        mapA0w2.put(entryA13.getKey(), Collections.unmodifiableMap(new HashMap((Map) entryA13.getValue())));
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(mapA0w2);
                    C3CY c3cy = new C3CY();
                    c3cy.A00 = mapUnmodifiableMap;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c3cy;
                } catch (Resources.NotFoundException unused) {
                    A01.A04("Resource with languages metadata doesn't exist.", new Object[0]);
                    return null;
                }
            }
            c60612ox = A01;
            objArr = new Object[0];
            str = "No metadata found in AndroidManifest.";
        }
        c60612ox.A04(str, objArr);
        return null;
    }

    public final HashSet A03() throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        try {
            packageInfo = this.A00.getPackageManager().getPackageInfo("com.facebook.orca", 128);
        } catch (PackageManager.NameNotFoundException unused) {
            A01.A02("App is not found in PackageManager", C18N.A1Z());
            packageInfo = null;
        }
        return (packageInfo == null || packageInfo.applicationInfo == null) ? AnonymousClass001.A0x() : A00(packageInfo);
    }
}
