package p000X;

import android.content.Context;
import android.util.Pair;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.1Gq */
/* loaded from: classes2.dex */
public final class C28871Gq {
    public static C28871Gq A03;
    public static final C28891Gs A04 = new C28891Gs();
    public String A00;
    public final File A01;
    public final Context A02;

    public C28871Gq(Context context) {
        Context applicationContext = context.getApplicationContext();
        C24750yX.A0C(applicationContext);
        this.A02 = applicationContext;
        this.A01 = C28891Gs.A00(context);
    }

    private File A00(Pair pair) {
        Object obj = pair.first;
        C24750yX.A0B(obj);
        File fileA02 = A02(((Number) obj).intValue());
        if (fileA02 == null) {
            AbstractC17300kB.A0A("PathFactory", "createRootPathFromType returned null for location=%d path=%s", pair.first, pair.second);
            String strA03 = this.A00;
            if (strA03 == null) {
                strA03 = C24750yX.A03(UUID.randomUUID());
            }
            this.A00 = strA03;
            fileA02 = AbstractC10760Rg.A01("cache/tmp_invalid_path/", strA03, this.A01);
        }
        Number number = (Number) pair.first;
        if (number != null) {
            int iIntValue = number.intValue();
            if (iIntValue == 1) {
                return AbstractC10760Rg.A01("app_", (String) pair.second, this.A01);
            }
            if (iIntValue == 0 || iIntValue == 2 || iIntValue == 3 || iIntValue == 4 || iIntValue == 5) {
                return new File(fileA02, (String) pair.second);
            }
        }
        throw AbstractC10760Rg.A04("Cask path factory cannot handle this location = ", (String) pair.second);
    }

    public static String A01(int i) {
        switch (i) {
            case 10218586:
            case 138054913:
            case 473546085:
            case 1904051472:
                return "__subdir__/__scope__";
            case 48548039:
            case 66030104:
            case 98646636:
            case 151248367:
            case 161920313:
            case 165347775:
            case 174162703:
            case 190271254:
            case 206282182:
            case 220276838:
            case 223050186:
            case 224418919:
            case 255545142:
            case 260613155:
            case 260695574:
            case 271598697:
            case 293742124:
            case 307490156:
            case 308917517:
            case 384226697:
            case 415481558:
            case 420392075:
            case 451743877:
            case 456305453:
            case 460096440:
            case 497628663:
            case 509038570:
            case 524768723:
            case 568363655:
            case 573037134:
            case 584232554:
            case 594169501:
            case 635079211:
            case 637626392:
            case 643864038:
            case 645945172:
            case 851163004:
            case 854604985:
            case 866422773:
            case 887820177:
            case 959865316:
            case 985553099:
            case 994116569:
            case 1019706016:
            case 1035141752:
            case 1037142839:
            case 1038016207:
            case 1065948245:
            case 1066260021:
            case 1066535188:
            case 1072552487:
            case 1081254815:
            case 1086546430:
            case 1107535437:
            case 1168227234:
            case 1189856734:
            case 1262111312:
            case 1269291405:
            case 1272714539:
            case 1294941106:
            case 1299897096:
            case 1305549502:
            case 1315794484:
            case 1318559679:
            case 1351418644:
            case 1366683637:
            case 1378515747:
            case 1389005024:
            case 1391773354:
            case 1413991895:
            case 1414289738:
            case 1430998545:
            case 1435855134:
            case 1490716940:
            case 1511590809:
            case 1553278242:
            case 1600430094:
            case 1611070953:
            case 1612606635:
            case 1628168637:
            case 1629850392:
            case 1643985837:
            case 1691298673:
            case 1702616264:
            case 1768078247:
            case 1800164712:
            case 1832390025:
            case 1899324092:
            case 1922394447:
            case 1939606743:
            case 1955369639:
            case 1980926205:
            case 2005493976:
            case 2027821978:
            case 2037153035:
            case 2041904105:
            case 2042316681:
            case 2045086227:
            case 2089273984:
            case 2091695129:
            case 2095650117:
                return "__scope__";
            case 216637974:
                return "__subdir__";
            case 815955336:
            case 1855827962:
                return "__version__";
            case 1852206675:
                return "__version__/__scope__";
            default:
                return null;
        }
    }

    public final File A02(int i) {
        switch (i) {
            case -1:
                throw AnonymousClass001.A0P("Invalid source path");
            case 0:
            case 1:
                return this.A01;
            case 2:
                return this.A02.getFilesDir();
            case 3:
                return this.A02.getCacheDir();
            case 4:
                return this.A02.getExternalFilesDir(null);
            case 5:
                return this.A02.getExternalCacheDir();
            default:
                throw AnonymousClass001.A0L("Cask path factory cannot handle this location");
        }
    }

    public File A03(Map map, int i) {
        String str;
        Pair pairA00 = C1S4.A00(i);
        String strA01 = A01(i);
        String str2 = null;
        if (strA01 != null && strA01.length() != 0) {
            String[] strArr = C1S4.A00;
            int i2 = 0;
            do {
                String str3 = strArr[i2];
                if (AbstractC18130li.A0V(strA01, str3, false) && (str = (String) map.get(str3)) != null && str.length() != 0) {
                    strA01 = AbstractC18140lj.A0Y(strA01, str3, str);
                }
                i2++;
            } while (i2 < 3);
            str2 = strA01;
        }
        Object obj = pairA00.first;
        Object objA0b = pairA00.second;
        if (str2 != null) {
            objA0b = AbstractC10760Rg.A0b((String) objA0b, str2, '/');
        }
        return A00(new Pair(obj, objA0b));
    }

    public Map A04(String str, int i) {
        List listA0t;
        File fileA00 = A00(C1S4.A00(i));
        if (!fileA00.isDirectory()) {
            return C05A.A0E();
        }
        String strA01 = A01(i);
        if (strA01 == null || strA01.length() == 0) {
            return C18O.A0x(fileA00, null);
        }
        List listA04 = new C03L("/").A04(strA01, 0);
        if (listA04.isEmpty()) {
            listA0t = C17700kr.A00;
        } else {
            ListIterator listIterator = listA04.listIterator(listA04.size());
            while (listIterator.hasPrevious()) {
                if (C18P.A09(listIterator) != 0) {
                    listA0t = C18P.A0t(listA04, listIterator);
                    break;
                }
            }
            listA0t = C17700kr.A00;
        }
        String[] strArrA1b = C18N.A1b(listA0t, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        mapA0w.put(fileA00, null);
        for (String str2 : strArrA1b) {
            boolean zAreEqual = C24750yX.areEqual(str2, str);
            Iterator itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                File file = (File) entryA13.getKey();
                Object value = entryA13.getValue();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    C09U c09u = new C09U(fileArrListFiles);
                    while (c09u.hasNext()) {
                        File file2 = (File) c09u.next();
                        if (file2.isDirectory()) {
                            mapA0w2.put(file2, zAreEqual ? file2.getName() : value);
                        }
                    }
                }
            }
            mapA0w.clear();
            mapA0w.putAll(mapA0w2);
            mapA0w2.clear();
        }
        return mapA0w;
    }
}
