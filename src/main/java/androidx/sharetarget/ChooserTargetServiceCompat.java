package androidx.sharetarget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.service.chooser.ChooserTarget;
import android.service.chooser.ChooserTargetService;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC122055ou;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C122045os;
import p000X.C122105p0;
import p000X.C18N;
import p000X.C46823MRn;
import p000X.CallableC44824L7g;
import p000X.ECE;
import p000X.L7R;
import p000X.MOB;
import p000X.NBR;
import p000X.O6I;
import p000X.OHQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class ChooserTargetServiceCompat extends ChooserTargetService {
    /* JADX WARN: Removed duplicated region for block: B:103:0x0260 A[Catch: Exception -> 0x0280, TryCatch #1 {Exception -> 0x0280, blocks: (B:96:0x0229, B:98:0x023f, B:100:0x0247, B:102:0x0253, B:103:0x0260, B:105:0x0268, B:107:0x027b), top: B:125:0x0229 }] */
    @Override // android.service.chooser.ChooserTargetService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List onGetChooserTargets(ComponentName componentName, IntentFilter intentFilter) {
        IconCompat iconCompatA00;
        Context context;
        int identifier;
        Bitmap bitmap;
        C46823MRn c46823MRn;
        Context applicationContext = getApplicationContext();
        if (NBR.A01 == null) {
            synchronized (NBR.A00) {
                if (NBR.A01 == null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(12));
                    intentA08.addCategory(AnonymousClass000.A00(110));
                    intentA08.setPackage(applicationContext.getPackageName());
                    List<ResolveInfo> listQueryIntentActivities = applicationContext.getPackageManager().queryIntentActivities(intentA08, 128);
                    if (listQueryIntentActivities != null) {
                        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                        while (it.hasNext()) {
                            ActivityInfo activityInfo = it.next().activityInfo;
                            Bundle bundle = ((PackageItemInfo) activityInfo).metaData;
                            if (bundle != null && bundle.containsKey("android.app.shortcuts")) {
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                XmlResourceParser xmlResourceParserLoadXmlMetaData = activityInfo.loadXmlMetaData(applicationContext.getPackageManager(), "android.app.shortcuts");
                                if (xmlResourceParserLoadXmlMetaData == null) {
                                    throw AbstractC10760Rg.A04("Failed to open android.app.shortcuts meta-data resource of ", ((PackageItemInfo) activityInfo).name);
                                }
                                while (true) {
                                    try {
                                        int next = xmlResourceParserLoadXmlMetaData.next();
                                        if (next == 1) {
                                            break;
                                        }
                                        if (next == 2 && xmlResourceParserLoadXmlMetaData.getName().equals("share-target")) {
                                            String strA00 = NBR.A00(xmlResourceParserLoadXmlMetaData, "targetClass");
                                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                            while (true) {
                                                int next2 = xmlResourceParserLoadXmlMetaData.next();
                                                if (next2 == 1) {
                                                    break;
                                                }
                                                if (next2 != 2) {
                                                    if (next2 == 3 && xmlResourceParserLoadXmlMetaData.getName().equals("share-target")) {
                                                        break;
                                                    }
                                                } else {
                                                    String name = xmlResourceParserLoadXmlMetaData.getName();
                                                    if (name.equals("data")) {
                                                        NBR.A00(xmlResourceParserLoadXmlMetaData, "scheme");
                                                        NBR.A00(xmlResourceParserLoadXmlMetaData, ConstantsKt.DEVICE_ID_HOST);
                                                        NBR.A00(xmlResourceParserLoadXmlMetaData, TraceFieldType.Port);
                                                        NBR.A00(xmlResourceParserLoadXmlMetaData, "path");
                                                        NBR.A00(xmlResourceParserLoadXmlMetaData, "pathPattern");
                                                        NBR.A00(xmlResourceParserLoadXmlMetaData, "pathPrefix");
                                                        String strA002 = NBR.A00(xmlResourceParserLoadXmlMetaData, "mimeType");
                                                        MOB mob = new MOB();
                                                        mob.A00 = strA002;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        arrayListA0t3.add(mob);
                                                    } else if (name.equals("category")) {
                                                        arrayListA0t4.add(NBR.A00(xmlResourceParserLoadXmlMetaData, "name"));
                                                    }
                                                }
                                            }
                                            if (arrayListA0t3.isEmpty() || strA00 == null || arrayListA0t4.isEmpty()) {
                                                c46823MRn = null;
                                            } else {
                                                MOB[] mobArr = (MOB[]) arrayListA0t3.toArray(new MOB[arrayListA0t3.size()]);
                                                String[] strArrA1b = AnonymousClass001.A1b(arrayListA0t4);
                                                c46823MRn = new C46823MRn();
                                                c46823MRn.A01 = mobArr;
                                                c46823MRn.A00 = strA00;
                                                c46823MRn.A02 = strArrA1b;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                            if (c46823MRn != null) {
                                                arrayListA0t2.add(c46823MRn);
                                            }
                                        }
                                    } catch (Exception e) {
                                        Log.e("ShareTargetXmlParser", "Failed to parse the Xml resource: ", e);
                                    }
                                }
                                xmlResourceParserLoadXmlMetaData.close();
                                arrayListA0t.addAll(arrayListA0t2);
                            }
                        }
                    }
                    NBR.A01 = arrayListA0t;
                }
            }
        }
        ArrayList arrayList = NBR.A01;
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C46823MRn c46823MRn2 = (C46823MRn) it2.next();
            if (c46823MRn2.A00.equals(componentName.getClassName())) {
                MOB[] mobArr2 = c46823MRn2.A01;
                int length = mobArr2.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (intentFilter.hasDataType(mobArr2[i].A00)) {
                        arrayListA0t5.add(c46823MRn2);
                        break;
                    }
                    i++;
                }
            }
        }
        if (!arrayListA0t5.isEmpty()) {
            ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = ShortcutInfoCompatSaverImpl.getInstance(applicationContext);
            try {
                List<C122045os> listA0t = shortcutInfoCompatSaverImpl != null ? (List) shortcutInfoCompatSaverImpl.A05.submit(new CallableC44824L7g(shortcutInfoCompatSaverImpl, 0)).get() : AnonymousClass001.A0t();
                if (listA0t != null && !listA0t.isEmpty()) {
                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                    for (C122045os c122045os : listA0t) {
                        Iterator it3 = arrayListA0t5.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                C46823MRn c46823MRn3 = (C46823MRn) it3.next();
                                if (c122045os.A0F.containsAll(Arrays.asList(c46823MRn3.A02))) {
                                    ComponentName componentName2 = new ComponentName(applicationContext.getPackageName(), c46823MRn3.A00);
                                    O6I o6i = new O6I();
                                    o6i.A01 = c122045os;
                                    o6i.A00 = componentName2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0t6.add(o6i);
                                    break;
                                }
                            }
                        }
                    }
                    if (arrayListA0t6.isEmpty()) {
                        return AnonymousClass001.A0t();
                    }
                    Collections.sort(arrayListA0t6);
                    ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                    int i2 = ((O6I) arrayListA0t6.get(0)).A01.A02;
                    Iterator it4 = arrayListA0t6.iterator();
                    float f = 1.0f;
                    while (it4.hasNext()) {
                        O6I o6i2 = (O6I) it4.next();
                        C122045os c122045os2 = o6i2.A01;
                        Icon iconA00 = null;
                        try {
                            C122105p0 c122105p0 = (C122105p0) shortcutInfoCompatSaverImpl.A05.submit(new OHQ(c122045os2.A0D, shortcutInfoCompatSaverImpl, 0)).get();
                            iconCompatA00 = null;
                            if (c122105p0 != null) {
                                String str = c122105p0.A02;
                                if (!TextUtils.isEmpty(str)) {
                                    try {
                                        context = shortcutInfoCompatSaverImpl.A00;
                                        identifier = RedexResourcesCompat.getIdentifier(context.getResources(), str, null, null);
                                    } catch (Exception unused) {
                                    }
                                    if (identifier != 0) {
                                        iconCompatA00 = IconCompat.A00(context.getResources(), context.getPackageName(), identifier);
                                    } else if (!TextUtils.isEmpty(c122105p0.A01) && (bitmap = (Bitmap) shortcutInfoCompatSaverImpl.A06.submit(new L7R(c122105p0, shortcutInfoCompatSaverImpl, 0)).get()) != null) {
                                        iconCompatA00 = IconCompat.A01(bitmap);
                                    }
                                }
                            }
                        } catch (Exception e2) {
                            Log.e("ChooserServiceCompat", "Failed to retrieve shortcut icon: ", e2);
                            iconCompatA00 = null;
                        }
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putString(ECE.A00(135), c122045os2.A0D);
                        int i3 = c122045os2.A02;
                        if (i2 != i3) {
                            f -= 0.01f;
                            i2 = i3;
                        }
                        CharSequence charSequence = c122045os2.A0B;
                        if (iconCompatA00 != null) {
                            iconA00 = AbstractC122055ou.A00(null, iconCompatA00);
                        }
                        arrayListA0t7.add(new ChooserTarget(charSequence, iconA00, f, o6i2.A00, bundleA0G));
                    }
                    return arrayListA0t7;
                }
            } catch (Exception e3) {
                Log.e("ChooserServiceCompat", "Failed to retrieve shortcuts: ", e3);
                return Collections.emptyList();
            }
        }
        return Collections.emptyList();
    }
}
