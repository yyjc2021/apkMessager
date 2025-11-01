package p000X;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.LongPressGesture;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.PanGesture;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.RawTouchGesture;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.RotationGesture;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.Gesture;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.TouchEvent;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TGW {
    public WeakReference A00;
    public TMF A01;

    public static void A00(MotionEvent motionEvent, TSB tsb) {
        if (tsb.A0C.booleanValue()) {
            int actionIndex = motionEvent.getActionIndex();
            long pointerId = motionEvent.getPointerId(actionIndex);
            Pair pair = (Pair) tsb.A0J.get(Long.valueOf(pointerId));
            if (pair != null) {
                TSB.A00(tsb, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), motionEvent.getX(actionIndex), motionEvent.getY(actionIndex), pointerId);
            }
        }
    }

    public synchronized void A01(TMF tmf) {
        this.A01 = tmf;
        if (tmf != null) {
            tmf.A00(this.A00);
        }
    }

    public void A02(WeakReference weakReference) {
        boolean z;
        if (weakReference != this.A00) {
            this.A00 = weakReference;
            z = true;
        } else {
            z = false;
        }
        synchronized (this) {
            if (z) {
                TMF tmf = this.A01;
                if (tmf != null) {
                    tmf.A00(this.A00);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x035f A[Catch: all -> 0x055e, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x0010, B:13:0x0015, B:15:0x0019, B:17:0x001d, B:19:0x0021, B:21:0x0025, B:23:0x0029, B:25:0x002d, B:27:0x0037, B:29:0x0041, B:31:0x0052, B:32:0x0055, B:33:0x0059, B:38:0x0068, B:40:0x0071, B:41:0x0079, B:43:0x00a2, B:45:0x00a8, B:47:0x00b4, B:100:0x0269, B:105:0x0277, B:107:0x027f, B:108:0x02a9, B:142:0x03ef, B:148:0x03fc, B:173:0x04b4, B:175:0x04b8, B:177:0x04bc, B:179:0x04c0, B:181:0x04c8, B:183:0x04f6, B:184:0x04fb, B:186:0x0503, B:187:0x0507, B:189:0x050d, B:191:0x0519, B:193:0x0521, B:195:0x0525, B:196:0x052b, B:197:0x052e, B:199:0x0536, B:200:0x053a, B:202:0x0540, B:204:0x054c, B:206:0x0550, B:207:0x0556, B:149:0x0401, B:151:0x0408, B:153:0x040c, B:155:0x042e, B:157:0x0438, B:163:0x0455, B:158:0x043d, B:160:0x044b, B:165:0x047b, B:167:0x0481, B:169:0x0491, B:171:0x049b, B:182:0x04d7, B:172:0x04a0, B:109:0x02ad, B:112:0x02b6, B:114:0x02bc, B:116:0x02cf, B:118:0x0315, B:120:0x0325, B:122:0x032b, B:123:0x0331, B:124:0x035b, B:129:0x0398, B:131:0x039e, B:132:0x03a0, B:134:0x03a8, B:136:0x03c8, B:137:0x03d5, B:139:0x03dd, B:141:0x03e3, B:125:0x035f, B:127:0x0367, B:128:0x038d, B:63:0x00d0, B:66:0x00d6, B:72:0x00e3, B:73:0x010b, B:75:0x0143, B:78:0x0150, B:80:0x015c, B:84:0x018e, B:83:0x0168, B:85:0x01b2, B:87:0x01c5, B:89:0x01cf, B:90:0x01d5, B:99:0x0267, B:94:0x0202, B:96:0x0208, B:97:0x0214, B:98:0x0244), top: B:216:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0401 A[Catch: all -> 0x055e, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x0010, B:13:0x0015, B:15:0x0019, B:17:0x001d, B:19:0x0021, B:21:0x0025, B:23:0x0029, B:25:0x002d, B:27:0x0037, B:29:0x0041, B:31:0x0052, B:32:0x0055, B:33:0x0059, B:38:0x0068, B:40:0x0071, B:41:0x0079, B:43:0x00a2, B:45:0x00a8, B:47:0x00b4, B:100:0x0269, B:105:0x0277, B:107:0x027f, B:108:0x02a9, B:142:0x03ef, B:148:0x03fc, B:173:0x04b4, B:175:0x04b8, B:177:0x04bc, B:179:0x04c0, B:181:0x04c8, B:183:0x04f6, B:184:0x04fb, B:186:0x0503, B:187:0x0507, B:189:0x050d, B:191:0x0519, B:193:0x0521, B:195:0x0525, B:196:0x052b, B:197:0x052e, B:199:0x0536, B:200:0x053a, B:202:0x0540, B:204:0x054c, B:206:0x0550, B:207:0x0556, B:149:0x0401, B:151:0x0408, B:153:0x040c, B:155:0x042e, B:157:0x0438, B:163:0x0455, B:158:0x043d, B:160:0x044b, B:165:0x047b, B:167:0x0481, B:169:0x0491, B:171:0x049b, B:182:0x04d7, B:172:0x04a0, B:109:0x02ad, B:112:0x02b6, B:114:0x02bc, B:116:0x02cf, B:118:0x0315, B:120:0x0325, B:122:0x032b, B:123:0x0331, B:124:0x035b, B:129:0x0398, B:131:0x039e, B:132:0x03a0, B:134:0x03a8, B:136:0x03c8, B:137:0x03d5, B:139:0x03dd, B:141:0x03e3, B:125:0x035f, B:127:0x0367, B:128:0x038d, B:63:0x00d0, B:66:0x00d6, B:72:0x00e3, B:73:0x010b, B:75:0x0143, B:78:0x0150, B:80:0x015c, B:84:0x018e, B:83:0x0168, B:85:0x01b2, B:87:0x01c5, B:89:0x01cf, B:90:0x01d5, B:99:0x0267, B:94:0x0202, B:96:0x0208, B:97:0x0214, B:98:0x0244), top: B:216:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x042e A[Catch: all -> 0x055e, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x0010, B:13:0x0015, B:15:0x0019, B:17:0x001d, B:19:0x0021, B:21:0x0025, B:23:0x0029, B:25:0x002d, B:27:0x0037, B:29:0x0041, B:31:0x0052, B:32:0x0055, B:33:0x0059, B:38:0x0068, B:40:0x0071, B:41:0x0079, B:43:0x00a2, B:45:0x00a8, B:47:0x00b4, B:100:0x0269, B:105:0x0277, B:107:0x027f, B:108:0x02a9, B:142:0x03ef, B:148:0x03fc, B:173:0x04b4, B:175:0x04b8, B:177:0x04bc, B:179:0x04c0, B:181:0x04c8, B:183:0x04f6, B:184:0x04fb, B:186:0x0503, B:187:0x0507, B:189:0x050d, B:191:0x0519, B:193:0x0521, B:195:0x0525, B:196:0x052b, B:197:0x052e, B:199:0x0536, B:200:0x053a, B:202:0x0540, B:204:0x054c, B:206:0x0550, B:207:0x0556, B:149:0x0401, B:151:0x0408, B:153:0x040c, B:155:0x042e, B:157:0x0438, B:163:0x0455, B:158:0x043d, B:160:0x044b, B:165:0x047b, B:167:0x0481, B:169:0x0491, B:171:0x049b, B:182:0x04d7, B:172:0x04a0, B:109:0x02ad, B:112:0x02b6, B:114:0x02bc, B:116:0x02cf, B:118:0x0315, B:120:0x0325, B:122:0x032b, B:123:0x0331, B:124:0x035b, B:129:0x0398, B:131:0x039e, B:132:0x03a0, B:134:0x03a8, B:136:0x03c8, B:137:0x03d5, B:139:0x03dd, B:141:0x03e3, B:125:0x035f, B:127:0x0367, B:128:0x038d, B:63:0x00d0, B:66:0x00d6, B:72:0x00e3, B:73:0x010b, B:75:0x0143, B:78:0x0150, B:80:0x015c, B:84:0x018e, B:83:0x0168, B:85:0x01b2, B:87:0x01c5, B:89:0x01cf, B:90:0x01d5, B:99:0x0267, B:94:0x0202, B:96:0x0208, B:97:0x0214, B:98:0x0244), top: B:216:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x044b A[Catch: all -> 0x055e, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x0010, B:13:0x0015, B:15:0x0019, B:17:0x001d, B:19:0x0021, B:21:0x0025, B:23:0x0029, B:25:0x002d, B:27:0x0037, B:29:0x0041, B:31:0x0052, B:32:0x0055, B:33:0x0059, B:38:0x0068, B:40:0x0071, B:41:0x0079, B:43:0x00a2, B:45:0x00a8, B:47:0x00b4, B:100:0x0269, B:105:0x0277, B:107:0x027f, B:108:0x02a9, B:142:0x03ef, B:148:0x03fc, B:173:0x04b4, B:175:0x04b8, B:177:0x04bc, B:179:0x04c0, B:181:0x04c8, B:183:0x04f6, B:184:0x04fb, B:186:0x0503, B:187:0x0507, B:189:0x050d, B:191:0x0519, B:193:0x0521, B:195:0x0525, B:196:0x052b, B:197:0x052e, B:199:0x0536, B:200:0x053a, B:202:0x0540, B:204:0x054c, B:206:0x0550, B:207:0x0556, B:149:0x0401, B:151:0x0408, B:153:0x040c, B:155:0x042e, B:157:0x0438, B:163:0x0455, B:158:0x043d, B:160:0x044b, B:165:0x047b, B:167:0x0481, B:169:0x0491, B:171:0x049b, B:182:0x04d7, B:172:0x04a0, B:109:0x02ad, B:112:0x02b6, B:114:0x02bc, B:116:0x02cf, B:118:0x0315, B:120:0x0325, B:122:0x032b, B:123:0x0331, B:124:0x035b, B:129:0x0398, B:131:0x039e, B:132:0x03a0, B:134:0x03a8, B:136:0x03c8, B:137:0x03d5, B:139:0x03dd, B:141:0x03e3, B:125:0x035f, B:127:0x0367, B:128:0x038d, B:63:0x00d0, B:66:0x00d6, B:72:0x00e3, B:73:0x010b, B:75:0x0143, B:78:0x0150, B:80:0x015c, B:84:0x018e, B:83:0x0168, B:85:0x01b2, B:87:0x01c5, B:89:0x01cf, B:90:0x01d5, B:99:0x0267, B:94:0x0202, B:96:0x0208, B:97:0x0214, B:98:0x0244), top: B:216:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0481 A[Catch: all -> 0x055e, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x0010, B:13:0x0015, B:15:0x0019, B:17:0x001d, B:19:0x0021, B:21:0x0025, B:23:0x0029, B:25:0x002d, B:27:0x0037, B:29:0x0041, B:31:0x0052, B:32:0x0055, B:33:0x0059, B:38:0x0068, B:40:0x0071, B:41:0x0079, B:43:0x00a2, B:45:0x00a8, B:47:0x00b4, B:100:0x0269, B:105:0x0277, B:107:0x027f, B:108:0x02a9, B:142:0x03ef, B:148:0x03fc, B:173:0x04b4, B:175:0x04b8, B:177:0x04bc, B:179:0x04c0, B:181:0x04c8, B:183:0x04f6, B:184:0x04fb, B:186:0x0503, B:187:0x0507, B:189:0x050d, B:191:0x0519, B:193:0x0521, B:195:0x0525, B:196:0x052b, B:197:0x052e, B:199:0x0536, B:200:0x053a, B:202:0x0540, B:204:0x054c, B:206:0x0550, B:207:0x0556, B:149:0x0401, B:151:0x0408, B:153:0x040c, B:155:0x042e, B:157:0x0438, B:163:0x0455, B:158:0x043d, B:160:0x044b, B:165:0x047b, B:167:0x0481, B:169:0x0491, B:171:0x049b, B:182:0x04d7, B:172:0x04a0, B:109:0x02ad, B:112:0x02b6, B:114:0x02bc, B:116:0x02cf, B:118:0x0315, B:120:0x0325, B:122:0x032b, B:123:0x0331, B:124:0x035b, B:129:0x0398, B:131:0x039e, B:132:0x03a0, B:134:0x03a8, B:136:0x03c8, B:137:0x03d5, B:139:0x03dd, B:141:0x03e3, B:125:0x035f, B:127:0x0367, B:128:0x038d, B:63:0x00d0, B:66:0x00d6, B:72:0x00e3, B:73:0x010b, B:75:0x0143, B:78:0x0150, B:80:0x015c, B:84:0x018e, B:83:0x0168, B:85:0x01b2, B:87:0x01c5, B:89:0x01cf, B:90:0x01d5, B:99:0x0267, B:94:0x0202, B:96:0x0208, B:97:0x0214, B:98:0x0244), top: B:216:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0503 A[Catch: all -> 0x055e, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x0010, B:13:0x0015, B:15:0x0019, B:17:0x001d, B:19:0x0021, B:21:0x0025, B:23:0x0029, B:25:0x002d, B:27:0x0037, B:29:0x0041, B:31:0x0052, B:32:0x0055, B:33:0x0059, B:38:0x0068, B:40:0x0071, B:41:0x0079, B:43:0x00a2, B:45:0x00a8, B:47:0x00b4, B:100:0x0269, B:105:0x0277, B:107:0x027f, B:108:0x02a9, B:142:0x03ef, B:148:0x03fc, B:173:0x04b4, B:175:0x04b8, B:177:0x04bc, B:179:0x04c0, B:181:0x04c8, B:183:0x04f6, B:184:0x04fb, B:186:0x0503, B:187:0x0507, B:189:0x050d, B:191:0x0519, B:193:0x0521, B:195:0x0525, B:196:0x052b, B:197:0x052e, B:199:0x0536, B:200:0x053a, B:202:0x0540, B:204:0x054c, B:206:0x0550, B:207:0x0556, B:149:0x0401, B:151:0x0408, B:153:0x040c, B:155:0x042e, B:157:0x0438, B:163:0x0455, B:158:0x043d, B:160:0x044b, B:165:0x047b, B:167:0x0481, B:169:0x0491, B:171:0x049b, B:182:0x04d7, B:172:0x04a0, B:109:0x02ad, B:112:0x02b6, B:114:0x02bc, B:116:0x02cf, B:118:0x0315, B:120:0x0325, B:122:0x032b, B:123:0x0331, B:124:0x035b, B:129:0x0398, B:131:0x039e, B:132:0x03a0, B:134:0x03a8, B:136:0x03c8, B:137:0x03d5, B:139:0x03dd, B:141:0x03e3, B:125:0x035f, B:127:0x0367, B:128:0x038d, B:63:0x00d0, B:66:0x00d6, B:72:0x00e3, B:73:0x010b, B:75:0x0143, B:78:0x0150, B:80:0x015c, B:84:0x018e, B:83:0x0168, B:85:0x01b2, B:87:0x01c5, B:89:0x01cf, B:90:0x01d5, B:99:0x0267, B:94:0x0202, B:96:0x0208, B:97:0x0214, B:98:0x0244), top: B:216:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0536 A[Catch: all -> 0x055e, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x0010, B:13:0x0015, B:15:0x0019, B:17:0x001d, B:19:0x0021, B:21:0x0025, B:23:0x0029, B:25:0x002d, B:27:0x0037, B:29:0x0041, B:31:0x0052, B:32:0x0055, B:33:0x0059, B:38:0x0068, B:40:0x0071, B:41:0x0079, B:43:0x00a2, B:45:0x00a8, B:47:0x00b4, B:100:0x0269, B:105:0x0277, B:107:0x027f, B:108:0x02a9, B:142:0x03ef, B:148:0x03fc, B:173:0x04b4, B:175:0x04b8, B:177:0x04bc, B:179:0x04c0, B:181:0x04c8, B:183:0x04f6, B:184:0x04fb, B:186:0x0503, B:187:0x0507, B:189:0x050d, B:191:0x0519, B:193:0x0521, B:195:0x0525, B:196:0x052b, B:197:0x052e, B:199:0x0536, B:200:0x053a, B:202:0x0540, B:204:0x054c, B:206:0x0550, B:207:0x0556, B:149:0x0401, B:151:0x0408, B:153:0x040c, B:155:0x042e, B:157:0x0438, B:163:0x0455, B:158:0x043d, B:160:0x044b, B:165:0x047b, B:167:0x0481, B:169:0x0491, B:171:0x049b, B:182:0x04d7, B:172:0x04a0, B:109:0x02ad, B:112:0x02b6, B:114:0x02bc, B:116:0x02cf, B:118:0x0315, B:120:0x0325, B:122:0x032b, B:123:0x0331, B:124:0x035b, B:129:0x0398, B:131:0x039e, B:132:0x03a0, B:134:0x03a8, B:136:0x03c8, B:137:0x03d5, B:139:0x03dd, B:141:0x03e3, B:125:0x035f, B:127:0x0367, B:128:0x038d, B:63:0x00d0, B:66:0x00d6, B:72:0x00e3, B:73:0x010b, B:75:0x0143, B:78:0x0150, B:80:0x015c, B:84:0x018e, B:83:0x0168, B:85:0x01b2, B:87:0x01c5, B:89:0x01cf, B:90:0x01d5, B:99:0x0267, B:94:0x0202, B:96:0x0208, B:97:0x0214, B:98:0x0244), top: B:216:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c5 A[Catch: all -> 0x055e, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000c, B:11:0x0010, B:13:0x0015, B:15:0x0019, B:17:0x001d, B:19:0x0021, B:21:0x0025, B:23:0x0029, B:25:0x002d, B:27:0x0037, B:29:0x0041, B:31:0x0052, B:32:0x0055, B:33:0x0059, B:38:0x0068, B:40:0x0071, B:41:0x0079, B:43:0x00a2, B:45:0x00a8, B:47:0x00b4, B:100:0x0269, B:105:0x0277, B:107:0x027f, B:108:0x02a9, B:142:0x03ef, B:148:0x03fc, B:173:0x04b4, B:175:0x04b8, B:177:0x04bc, B:179:0x04c0, B:181:0x04c8, B:183:0x04f6, B:184:0x04fb, B:186:0x0503, B:187:0x0507, B:189:0x050d, B:191:0x0519, B:193:0x0521, B:195:0x0525, B:196:0x052b, B:197:0x052e, B:199:0x0536, B:200:0x053a, B:202:0x0540, B:204:0x054c, B:206:0x0550, B:207:0x0556, B:149:0x0401, B:151:0x0408, B:153:0x040c, B:155:0x042e, B:157:0x0438, B:163:0x0455, B:158:0x043d, B:160:0x044b, B:165:0x047b, B:167:0x0481, B:169:0x0491, B:171:0x049b, B:182:0x04d7, B:172:0x04a0, B:109:0x02ad, B:112:0x02b6, B:114:0x02bc, B:116:0x02cf, B:118:0x0315, B:120:0x0325, B:122:0x032b, B:123:0x0331, B:124:0x035b, B:129:0x0398, B:131:0x039e, B:132:0x03a0, B:134:0x03a8, B:136:0x03c8, B:137:0x03d5, B:139:0x03dd, B:141:0x03e3, B:125:0x035f, B:127:0x0367, B:128:0x038d, B:63:0x00d0, B:66:0x00d6, B:72:0x00e3, B:73:0x010b, B:75:0x0143, B:78:0x0150, B:80:0x015c, B:84:0x018e, B:83:0x0168, B:85:0x01b2, B:87:0x01c5, B:89:0x01cf, B:90:0x01d5, B:99:0x0267, B:94:0x0202, B:96:0x0208, B:97:0x0214, B:98:0x0244), top: B:216:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A03(MotionEvent motionEvent, int i) {
        boolean z;
        float fA04;
        TSB tsb;
        int actionMasked;
        Float f;
        boolean z2;
        Float f2;
        Map map;
        Gesture.GestureType gestureType;
        Set set;
        Set set2;
        Object objRemove;
        Boolean boolValueOf;
        Map map2;
        Gesture.GestureType gestureType2;
        long jA00;
        TMF tmf = this.A01;
        if (tmf == null) {
            return false;
        }
        TVk tVk = tmf.A00;
        if (tVk == null || tVk.A0F == null || tVk.A08 == null || tVk.A07 == null || tVk.A09 == null || tVk.A06 == null || tVk.A0A == null || tVk.A0B == null || tVk.A0M.remove(motionEvent)) {
            z = false;
        } else {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (motionEventObtain.getAction() == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - tVk.A02 > ViewConfiguration.getDoubleTapTimeout()) {
                    TVk.A02(tVk);
                }
                tVk.A02 = jCurrentTimeMillis;
                tVk.A0R = false;
            }
            tVk.A0G.add(motionEventObtain);
            if (i != 0) {
                boolean z3 = i == 2;
                View viewA0h = AbstractC36435HSq.A0h(tVk.A0F);
                float fA05 = 0.0f;
                if (viewA0h != null) {
                    fA04 = AbstractC36435HSq.A04(viewA0h);
                    fA05 = AbstractC36435HSq.A05(viewA0h);
                } else {
                    fA04 = 0.0f;
                }
                TXo tXo = tVk.A08;
                tXo.A03 = z3;
                tXo.A01 = fA04;
                tXo.A02 = fA05;
                C58393TCu c58393TCu = tVk.A07;
                c58393TCu.A02 = z3;
                c58393TCu.A00 = fA04;
                c58393TCu.A01 = fA05;
                C58427TEv c58427TEv = tVk.A09;
                c58427TEv.A02 = z3;
                c58427TEv.A00 = fA04;
                c58427TEv.A01 = fA05;
                tVk.A06.onTouchEvent(motionEventObtain);
                C57214Six c57214Six = tVk.A0A;
                int actionMasked2 = motionEventObtain.getActionMasked();
                Boolean bool = c57214Six.A0A;
                if (bool == null || !bool.booleanValue()) {
                    if (actionMasked2 == 5 && motionEventObtain.getPointerCount() == 2) {
                        c57214Six.A07 = motionEventObtain.getPointerId(0);
                        c57214Six.A08 = motionEventObtain.getPointerId(1);
                        c57214Six.A03 = motionEventObtain.getX(motionEventObtain.findPointerIndex(c57214Six.A07));
                        c57214Six.A05 = motionEventObtain.getY(motionEventObtain.findPointerIndex(c57214Six.A07));
                        c57214Six.A04 = motionEventObtain.getX(motionEventObtain.findPointerIndex(c57214Six.A08));
                        float y = motionEventObtain.getY(motionEventObtain.findPointerIndex(c57214Six.A08));
                        c57214Six.A06 = y;
                        c57214Six.A02 = 0.0f;
                        c57214Six.A00 = (c57214Six.A03 + c57214Six.A04) / 2.0f;
                        c57214Six.A01 = (c57214Six.A05 + y) / 2.0f;
                        boolValueOf = Boolean.valueOf(c57214Six.A09.A03.A0P.contains(Gesture.GestureType.ROTATE));
                        c57214Six.A0A = boolValueOf;
                    }
                    tsb = tVk.A0B;
                    actionMasked = motionEventObtain.getActionMasked();
                    if (actionMasked == 0) {
                        if (tsb.A0C.booleanValue()) {
                            long pointerId = motionEventObtain.getPointerId(0);
                            float x = motionEventObtain.getX();
                            float y2 = motionEventObtain.getY();
                            tsb.A0J.put(Long.valueOf(pointerId), new Pair(Float.valueOf(x), Float.valueOf(y2)));
                            TSB.A01(tsb, x, y2, pointerId);
                        }
                        tsb.A0K = true;
                        tsb.A0D = null;
                        tsb.A0E = null;
                        tsb.A0G = null;
                        tsb.A0H = null;
                    } else if (actionMasked == 2) {
                        if (tsb.A0C.booleanValue()) {
                            for (int i2 = 0; i2 < motionEventObtain.getPointerCount(); i2++) {
                                long pointerId2 = motionEventObtain.getPointerId(i2);
                                Pair pair = (Pair) tsb.A0J.get(Long.valueOf(pointerId2));
                                if (pair != null) {
                                    float fFloatValue = ((Float) pair.first).floatValue();
                                    float fFloatValue2 = ((Float) pair.second).floatValue();
                                    float x2 = motionEventObtain.getX(i2);
                                    float y3 = motionEventObtain.getY(i2);
                                    C58427TEv c58427TEv2 = tsb.A08;
                                    TouchEvent touchEvent = new TouchEvent(x2, y3, pointerId2, TouchEvent.TouchEventType.MOVE, System.currentTimeMillis(), c58427TEv2.A02, c58427TEv2.A00, c58427TEv2.A01);
                                    TVk tVk2 = c58427TEv2.A03;
                                    TVk.A06(tVk2, touchEvent);
                                    Map map3 = tVk2.A0I;
                                    Long lValueOf = Long.valueOf(pointerId2);
                                    if (map3.containsKey(lValueOf)) {
                                        Long l = (Long) map3.get(lValueOf);
                                        long jLongValue = l.longValue();
                                        if (map3.size() == 1 && TVk.A08(tVk2, jLongValue)) {
                                            tVk2.A0O.add(l);
                                        } else {
                                            RawTouchGesture rawTouchGesture = new RawTouchGesture(jLongValue, x2, y3, Gesture.GestureState.CHANGED, c58427TEv2.A02, c58427TEv2.A00, c58427TEv2.A01);
                                            rawTouchGesture.translateX = x2 - fFloatValue;
                                            rawTouchGesture.translateY = y3 - fFloatValue2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            TVk.A05(tVk2, rawTouchGesture);
                                        }
                                    }
                                }
                            }
                        }
                        if (motionEventObtain.getPointerCount() > 1) {
                            tsb.A0K = false;
                        }
                        if (tsb.A0B.booleanValue()) {
                            MotionEvent motionEvent2 = tsb.A07;
                            AnonymousClass066.A00(motionEvent2);
                            int x3 = (int) (motionEventObtain.getX() - motionEvent2.getX());
                            int y4 = (int) (motionEventObtain.getY() - motionEvent2.getY());
                            if ((x3 * x3) + (y4 * y4) > tsb.A04) {
                                tsb.A05.removeCallbacks(tsb.A0I);
                                tsb.A0B = false;
                            }
                        }
                        if (tsb.A0A.booleanValue() && motionEventObtain.getPointerId(0) == 0) {
                            tsb.A00 = motionEventObtain.getX();
                            tsb.A01 = motionEventObtain.getY();
                        }
                    } else if (actionMasked == 5) {
                        if (tsb.A0C.booleanValue()) {
                            int actionIndex = motionEventObtain.getActionIndex();
                            long pointerId3 = motionEventObtain.getPointerId(actionIndex);
                            float x4 = motionEventObtain.getX(actionIndex);
                            float y5 = motionEventObtain.getY(actionIndex);
                            tsb.A0J.put(Long.valueOf(pointerId3), new Pair(Float.valueOf(x4), Float.valueOf(y5)));
                            TSB.A01(tsb, x4, y5, pointerId3);
                        }
                        tsb.A0K = false;
                    }
                    tsb.A06.onTouchEvent(motionEventObtain);
                    if (actionMasked == 1 || actionMasked == 3) {
                        A00(motionEventObtain, tsb);
                        f = tsb.A0G;
                        if (f != null && (f2 = tsb.A0E) != null) {
                            C58427TEv c58427TEv3 = tsb.A08;
                            float fFloatValue3 = f2.floatValue();
                            float fFloatValue4 = tsb.A0F.floatValue();
                            float fFloatValue5 = f.floatValue();
                            float fFloatValue6 = tsb.A0H.floatValue();
                            TVk tVk3 = c58427TEv3.A03;
                            map = tVk3.A0J;
                            gestureType = Gesture.GestureType.PAN;
                            if (map.containsKey(gestureType)) {
                                long jA0P = AbstractC56224RyX.A0P(gestureType, map);
                                if (TVk.A08(tVk3, jA0P)) {
                                    tVk3.A0N.add(gestureType);
                                } else {
                                    PanGesture panGesture = new PanGesture(jA0P, fFloatValue3, fFloatValue4, Gesture.GestureState.ENDED, c58427TEv3.A02, c58427TEv3.A00, c58427TEv3.A01);
                                    panGesture.translateX = fFloatValue3 - fFloatValue5;
                                    panGesture.translateY = fFloatValue4 - fFloatValue6;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    TVk.A05(tVk3, panGesture);
                                }
                            }
                        }
                        tsb.A0D = null;
                        float f3 = tsb.A00;
                        float f4 = tsb.A01;
                        if (tsb.A09.booleanValue()) {
                            if (z2) {
                            }
                            tsb.A05.removeCallbacks(tsb.A0I);
                            tsb.A0B = false;
                            tsb.A0K = true;
                            tsb.A02 = 0.0f;
                            tsb.A03 = 0.0f;
                            tsb.A0G = null;
                            tsb.A0H = null;
                        } else {
                            z2 = tsb.A0A.booleanValue();
                            if (z2) {
                                tsb.A0A = false;
                                C58427TEv c58427TEv4 = tsb.A08;
                                TVk tVk4 = c58427TEv4.A03;
                                Map map4 = tVk4.A0J;
                                Gesture.GestureType gestureType3 = Gesture.GestureType.LONG_PRESS;
                                if (map4.containsKey(gestureType3)) {
                                    long jA0P2 = AbstractC56224RyX.A0P(gestureType3, map4);
                                    if (TVk.A08(tVk4, jA0P2)) {
                                        tVk4.A0N.add(gestureType3);
                                    } else {
                                        TVk.A05(tVk4, new LongPressGesture(jA0P2, f3, f4, Gesture.GestureState.ENDED, c58427TEv4.A02, c58427TEv4.A00, c58427TEv4.A01));
                                    }
                                }
                            }
                            tsb.A05.removeCallbacks(tsb.A0I);
                            tsb.A0B = false;
                            tsb.A0K = true;
                            tsb.A02 = 0.0f;
                            tsb.A03 = 0.0f;
                            tsb.A0G = null;
                            tsb.A0H = null;
                        }
                    } else if (actionMasked == 6) {
                        A00(motionEventObtain, tsb);
                    }
                    if (tVk.A00 != 0) {
                        set = tVk.A0N;
                        if (set.size() > 0) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                Object objRemove2 = tVk.A0J.remove(it.next());
                                if (objRemove2 != null && (objRemove = tVk.A0K.remove(objRemove2)) != null && objRemove == SUE.GESTURE_IS_HANDLED_BY_ENGINE) {
                                    tVk.A00--;
                                }
                            }
                            set.clear();
                        }
                        set2 = tVk.A0O;
                        if (!set2.isEmpty()) {
                            Iterator it2 = set2.iterator();
                            while (it2.hasNext()) {
                                Object objRemove3 = tVk.A0K.remove(it2.next());
                                if (objRemove3 != null && objRemove3 == SUE.GESTURE_IS_HANDLED_BY_ENGINE) {
                                    tVk.A00--;
                                }
                            }
                            set2.clear();
                        }
                        z = true;
                    } else if (!tVk.A0R || tVk.A01 > 0) {
                        tVk.A0H.add(motionEventObtain);
                        set = tVk.A0N;
                        if (set.size() > 0) {
                        }
                        set2 = tVk.A0O;
                        if (!set2.isEmpty()) {
                        }
                        z = true;
                    } else {
                        List list = tVk.A0H;
                        if (!list.isEmpty()) {
                            list.add(motionEventObtain);
                            tVk.A04.post(new Tt4(tVk));
                            z = true;
                        }
                        z = false;
                    }
                } else {
                    int pointerId4 = motionEventObtain.getPointerId(motionEventObtain.getActionIndex());
                    int i3 = c57214Six.A07;
                    if (pointerId4 != i3) {
                        boolean z4 = pointerId4 == c57214Six.A08;
                        if (actionMasked2 != 0 && actionMasked2 != 3 && actionMasked2 != 1) {
                            if (actionMasked2 != 6) {
                                if (z4) {
                                }
                            } else if (actionMasked2 == 2) {
                                if (i3 != -1) {
                                    boolean z5 = c57214Six.A08 != -1;
                                    boolean z6 = motionEventObtain.getPointerCount() >= 2;
                                    if (z4 && z6 && z5) {
                                        float x5 = motionEventObtain.getX(motionEventObtain.findPointerIndex(c57214Six.A07));
                                        float y6 = motionEventObtain.getY(motionEventObtain.findPointerIndex(c57214Six.A07));
                                        float x6 = motionEventObtain.getX(motionEventObtain.findPointerIndex(c57214Six.A08));
                                        float y7 = motionEventObtain.getY(motionEventObtain.findPointerIndex(c57214Six.A08));
                                        float f5 = c57214Six.A04 - c57214Six.A03;
                                        float f6 = c57214Six.A06 - c57214Six.A05;
                                        float f7 = x6 - x5;
                                        float f8 = y7 - y6;
                                        float fAtan2 = (float) Math.atan2(AbstractC56224RyX.A02(f5, f8, f6, f7), AbstractC56224RyX.A01(f5, f7, f6, f8));
                                        c57214Six.A02 = fAtan2;
                                        c57214Six.A00 = (x5 + x6) / 2.0f;
                                        c57214Six.A01 = (y6 + y7) / 2.0f;
                                        C58393TCu c58393TCu2 = c57214Six.A09;
                                        TVk tVk5 = c58393TCu2.A03;
                                        Map map5 = tVk5.A0J;
                                        Gesture.GestureType gestureType4 = Gesture.GestureType.ROTATE;
                                        if (map5.containsKey(gestureType4) || Math.abs(fAtan2) >= 0.05f) {
                                            tVk5.A0R = true;
                                            float f9 = c57214Six.A00;
                                            float f10 = c57214Six.A01;
                                            if (map5.containsKey(gestureType4)) {
                                                jA00 = AbstractC56224RyX.A0P(gestureType4, map5);
                                                if (TVk.A08(tVk5, jA00)) {
                                                }
                                            } else {
                                                jA00 = TVk.A00(tVk5, gestureType4);
                                                RotationGesture rotationGesture = new RotationGesture(jA00, f9, f10, Gesture.GestureState.BEGAN, c58393TCu2.A02, c58393TCu2.A00, c58393TCu2.A01);
                                                rotationGesture.angle = fAtan2;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                TVk.A05(tVk5, rotationGesture);
                                            }
                                            RotationGesture rotationGesture2 = new RotationGesture(jA00, f9, f10, Gesture.GestureState.CHANGED, c58393TCu2.A02, c58393TCu2.A00, c58393TCu2.A01);
                                            rotationGesture2.angle = fAtan2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            TVk.A05(tVk5, rotationGesture2);
                                        }
                                    }
                                }
                            }
                            tsb = tVk.A0B;
                            actionMasked = motionEventObtain.getActionMasked();
                            if (actionMasked == 0) {
                            }
                            tsb.A06.onTouchEvent(motionEventObtain);
                            if (actionMasked == 1) {
                                A00(motionEventObtain, tsb);
                                f = tsb.A0G;
                                if (f != null) {
                                    C58427TEv c58427TEv32 = tsb.A08;
                                    float fFloatValue32 = f2.floatValue();
                                    float fFloatValue42 = tsb.A0F.floatValue();
                                    float fFloatValue52 = f.floatValue();
                                    float fFloatValue62 = tsb.A0H.floatValue();
                                    TVk tVk32 = c58427TEv32.A03;
                                    map = tVk32.A0J;
                                    gestureType = Gesture.GestureType.PAN;
                                    if (map.containsKey(gestureType)) {
                                    }
                                }
                                tsb.A0D = null;
                                float f32 = tsb.A00;
                                float f42 = tsb.A01;
                                if (tsb.A09.booleanValue()) {
                                }
                            }
                        }
                        c57214Six.A07 = -1;
                        c57214Six.A08 = -1;
                        C58393TCu c58393TCu3 = c57214Six.A09;
                        TVk tVk6 = c58393TCu3.A03;
                        map2 = tVk6.A0J;
                        gestureType2 = Gesture.GestureType.ROTATE;
                        if (map2.containsKey(gestureType2)) {
                            long jA0P3 = AbstractC56224RyX.A0P(gestureType2, map2);
                            if (TVk.A08(tVk6, jA0P3)) {
                                tVk6.A0N.add(gestureType2);
                            } else {
                                float f11 = c57214Six.A02;
                                RotationGesture rotationGesture3 = new RotationGesture(jA0P3, c57214Six.A00, c57214Six.A01, Gesture.GestureState.ENDED, c58393TCu3.A02, c58393TCu3.A00, c58393TCu3.A01);
                                rotationGesture3.angle = f11;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                TVk.A05(tVk6, rotationGesture3);
                            }
                        }
                        boolValueOf = null;
                        c57214Six.A0A = boolValueOf;
                        tsb = tVk.A0B;
                        actionMasked = motionEventObtain.getActionMasked();
                        if (actionMasked == 0) {
                        }
                        tsb.A06.onTouchEvent(motionEventObtain);
                        if (actionMasked == 1) {
                        }
                    } else {
                        if (actionMasked2 != 0) {
                            if (actionMasked2 != 6) {
                            }
                            tsb = tVk.A0B;
                            actionMasked = motionEventObtain.getActionMasked();
                            if (actionMasked == 0) {
                            }
                            tsb.A06.onTouchEvent(motionEventObtain);
                            if (actionMasked == 1) {
                            }
                        }
                        c57214Six.A07 = -1;
                        c57214Six.A08 = -1;
                        C58393TCu c58393TCu32 = c57214Six.A09;
                        TVk tVk62 = c58393TCu32.A03;
                        map2 = tVk62.A0J;
                        gestureType2 = Gesture.GestureType.ROTATE;
                        if (map2.containsKey(gestureType2)) {
                        }
                        boolValueOf = null;
                        c57214Six.A0A = boolValueOf;
                        tsb = tVk.A0B;
                        actionMasked = motionEventObtain.getActionMasked();
                        if (actionMasked == 0) {
                        }
                        tsb.A06.onTouchEvent(motionEventObtain);
                        if (actionMasked == 1) {
                        }
                    }
                }
            }
        }
        return z;
    }
}
