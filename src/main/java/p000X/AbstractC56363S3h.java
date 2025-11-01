package p000X;

import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p002ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.compose.runtime.Recomposer;
import com.facebook.orca.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.S3h */
/* loaded from: classes11.dex */
public abstract class AbstractC56363S3h extends ViewGroup {
    public IBinder A00;
    public U96 A01;
    public THR A02;
    public WeakReference A03;
    public Function0 A04;
    public boolean A05;
    public boolean A06;

    public AbstractC56363S3h(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.A04 = NEO.A00.A00(this);
    }

    private final void A00() {
        if (!this.A05) {
            throw AnonymousClass001.A0q(AbstractC10760Rg.A0k("Cannot add views to ", AnonymousClass001.A0X(this), "; only Compose content is supported"));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:193:0x0027, code lost:
    
        r0 = r13.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0029, code lost:
    
        if (r0 == null) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x002b, code lost:
    
        r10 = (p000X.THR) r0.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0031, code lost:
    
        if (r10 == 0) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0035, code lost:
    
        if ((r10 instanceof androidx.compose.runtime.Recomposer) == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0040, code lost:
    
        if (p000X.AbstractC56224RyX.A0E(((androidx.compose.runtime.Recomposer) r10).A0L) <= 0) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x011c, code lost:
    
        if (r13.isAttachedToWindow() != false) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x011e, code lost:
    
        r2 = p000X.AnonymousClass001.A0k();
        r2.append("Cannot locate windowRecomposer; View ");
        r2.append((java.lang.Object) r13);
        r0 = p000X.AnonymousClass001.A0e(" is not attached to a window", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0135, code lost:
    
        r8 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0136, code lost:
    
        r3 = r8.getParent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x013c, code lost:
    
        if ((r3 instanceof android.view.View) == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0148, code lost:
    
        if (((android.view.View) r3).getId() == 16908290) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x014a, code lost:
    
        r8 = (android.view.View) r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x014e, code lost:
    
        r10 = p000X.AbstractC58483TIu.A00(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0152, code lost:
    
        if (r10 != null) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0154, code lost:
    
        r5 = p000X.C0AR.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x015e, code lost:
    
        if (android.os.Looper.myLooper() != android.os.Looper.getMainLooper()) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0160, code lost:
    
        r0 = (p000X.InterfaceC09530Lf) p000X.C44063Kq2.A0B.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0168, code lost:
    
        r3 = r0.plus(r5);
        r0 = (p000X.ECC) r3.get(p000X.ECC.A00);
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0175, code lost:
    
        if (r0 == null) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0177, code lost:
    
        r9 = new androidx.compose.runtime.PausableMonotonicFrameClock();
        r9.A01 = r0;
        r2 = new p000X.C58390TCq();
        r9.A00 = r2;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r0 = r2.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0189, code lost:
    
        monitor-enter(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x018b, code lost:
    
        r0 = (p000X.InterfaceC09530Lf) p000X.C44063Kq2.A0A.get();
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0193, code lost:
    
        if (r0 != null) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x019d, code lost:
    
        r2.A02 = false;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x019f, code lost:
    
        monitor-exit(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x01a0, code lost:
    
        r11 = new p000X.C03G();
        r2 = (p000X.UE2) r3.get(p000X.UE2.A00);
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x01ad, code lost:
    
        if (r2 != null) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x01af, code lost:
    
        r2 = new p000X.C58643TaG();
        r11.element = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x01b6, code lost:
    
        if (r9 == 0) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x01b8, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x01b9, code lost:
    
        r2 = r3.plus(r5).plus(r2);
        r10 = new androidx.compose.runtime.Recomposer();
        r5 = new p000X.C58609TZi(p000X.C59819TyB.A00(r10, 29));
        r10.A05 = r5;
        r10.A0A = p000X.AnonymousClass001.A0S();
        r10.A0C = p000X.AnonymousClass001.A0t();
        r10.A04 = new p000X.C2JQ(6);
        r10.A08 = p000X.C59779TxW.A02(new p000X.InterfaceC60165UBv[16]);
        r10.A0E = p000X.AnonymousClass001.A0t();
        r10.A0F = p000X.AnonymousClass001.A0t();
        r10.A02 = new p000X.C42121sv(6);
        r10.A06 = new p000X.TBY();
        r0 = p000X.AbstractC42111su.A00;
        r10.A03 = new p000X.C42121sv(6);
        r10.A01 = new p000X.C42121sv(6);
        r10.A0L = new p000X.C0VW(p000X.SUM.A03);
        r10.A09 = new p000X.C58531TMa();
        r3 = new p000X.C2tq((p000X.InterfaceC880948m) r2.get(p000X.InterfaceC880948m.A00));
        r3.BUu(p000X.C59831TyN.A00(r10, 34));
        r10.A0K = r3;
        r10.A0H = r2.plus(r5).plus(r3);
        r10.A07 = new p000X.T9n(r10);
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r0 = r10.A0A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x025a, code lost:
    
        monitor-enter(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x025b, code lost:
    
        r10.A0M = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x025d, code lost:
    
        monitor-exit(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x025e, code lost:
    
        r12 = p000X.AbstractC42831uN.A02(r2);
        r0 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0266, code lost:
    
        if (r0 == null) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0268, code lost:
    
        r2 = r0.getLifecycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x026c, code lost:
    
        if (r2 == null) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x026e, code lost:
    
        r8.addOnAttachStateChangeListener(new p000X.ViewOnAttachStateChangeListenerC36671HbK(r10, r8, 1));
        r2.addObserver(new p000X.C58762TcG(r8, r9, r10, r11, r12));
        r8.setTag(com.facebook.orca.R.id._name_removed__res_0x7f0b0107, r10);
        r7 = p000X.C102934rL.A00;
        r3 = r8.getHandler();
        r0 = p000X.AbstractC42641u3.A00;
        r8.addOnAttachStateChangeListener(new p000X.HUB(p000X.AbstractC42681u7.A02(null, new p000X.C42651u4(r3, "windowRecomposer cleanup", false).A01, new p000X.L74(r8, r10, null, 15), r7, 2), 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x02ad, code lost:
    
        if ((r10 instanceof androidx.compose.runtime.Recomposer) == false) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x02af, code lost:
    
        r10 = (androidx.compose.runtime.Recomposer) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0356, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:?, code lost:
    
        throw p000X.AnonymousClass001.A0P("no AndroidUiDispatcher for this thread");
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:?, code lost:
    
        throw p000X.AnonymousClass001.A0P(p000X.AnonymousClass001.A0Z(r8, "ViewTreeLifecycleOwner not found from ", p000X.AnonymousClass001.A0k()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:?, code lost:
    
        throw r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:?, code lost:
    
        throw p000X.AnonymousClass001.A0P("root viewTreeParentCompositionContext is not a Recomposer");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:295:0x02fc, B:300:0x030b], limit reached: 178 */
    /* JADX WARN: Removed duplicated region for block: B:203:0x005a A[Catch: all -> 0x0363, TryCatch #1 {all -> 0x0363, blocks: (B:183:0x0006, B:185:0x000c, B:187:0x0012, B:188:0x0016, B:190:0x001a, B:193:0x0027, B:195:0x002b, B:197:0x0033, B:199:0x0037, B:231:0x0118, B:233:0x011e, B:234:0x0130, B:329:0x0362, B:236:0x0136, B:238:0x013e, B:240:0x014a, B:241:0x014e, B:243:0x0154, B:245:0x0160, B:246:0x0168, B:248:0x0177, B:249:0x0189, B:255:0x019f, B:324:0x0357, B:256:0x01a0, B:258:0x01af, B:261:0x01b9, B:262:0x025a, B:264:0x025d, B:265:0x025e, B:267:0x0268, B:269:0x026e, B:322:0x0347, B:251:0x018b, B:253:0x0195, B:270:0x02ab, B:272:0x02af, B:326:0x0359, B:273:0x02b1, B:275:0x02b5, B:278:0x02c2, B:201:0x0042, B:203:0x005a, B:204:0x007d, B:206:0x0086, B:207:0x0087, B:328:0x0361, B:208:0x008c, B:210:0x0092, B:212:0x009a, B:215:0x00b0, B:217:0x00bb, B:223:0x00ee, B:225:0x00fd, B:227:0x0109, B:228:0x010f, B:279:0x02ca, B:281:0x02d2, B:282:0x02d5, B:284:0x02d9, B:287:0x02e4, B:290:0x02ed, B:292:0x02f1, B:294:0x02f7, B:295:0x02fc, B:296:0x0301, B:298:0x0307, B:300:0x030b, B:302:0x0313, B:304:0x0319, B:308:0x0321, B:310:0x0327, B:311:0x032b, B:312:0x032e, B:316:0x0336, B:319:0x033b, B:320:0x033f, B:219:0x00bf, B:222:0x00d7, B:214:0x009e, B:220:0x00d1, B:205:0x007e, B:254:0x019d, B:263:0x025b), top: B:337:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0092 A[Catch: all -> 0x0363, TryCatch #1 {all -> 0x0363, blocks: (B:183:0x0006, B:185:0x000c, B:187:0x0012, B:188:0x0016, B:190:0x001a, B:193:0x0027, B:195:0x002b, B:197:0x0033, B:199:0x0037, B:231:0x0118, B:233:0x011e, B:234:0x0130, B:329:0x0362, B:236:0x0136, B:238:0x013e, B:240:0x014a, B:241:0x014e, B:243:0x0154, B:245:0x0160, B:246:0x0168, B:248:0x0177, B:249:0x0189, B:255:0x019f, B:324:0x0357, B:256:0x01a0, B:258:0x01af, B:261:0x01b9, B:262:0x025a, B:264:0x025d, B:265:0x025e, B:267:0x0268, B:269:0x026e, B:322:0x0347, B:251:0x018b, B:253:0x0195, B:270:0x02ab, B:272:0x02af, B:326:0x0359, B:273:0x02b1, B:275:0x02b5, B:278:0x02c2, B:201:0x0042, B:203:0x005a, B:204:0x007d, B:206:0x0086, B:207:0x0087, B:328:0x0361, B:208:0x008c, B:210:0x0092, B:212:0x009a, B:215:0x00b0, B:217:0x00bb, B:223:0x00ee, B:225:0x00fd, B:227:0x0109, B:228:0x010f, B:279:0x02ca, B:281:0x02d2, B:282:0x02d5, B:284:0x02d9, B:287:0x02e4, B:290:0x02ed, B:292:0x02f1, B:294:0x02f7, B:295:0x02fc, B:296:0x0301, B:298:0x0307, B:300:0x030b, B:302:0x0313, B:304:0x0319, B:308:0x0321, B:310:0x0327, B:311:0x032b, B:312:0x032e, B:316:0x0336, B:319:0x033b, B:320:0x033f, B:219:0x00bf, B:222:0x00d7, B:214:0x009e, B:220:0x00d1, B:205:0x007e, B:254:0x019d, B:263:0x025b), top: B:337:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00bb A[Catch: all -> 0x0363, TryCatch #1 {all -> 0x0363, blocks: (B:183:0x0006, B:185:0x000c, B:187:0x0012, B:188:0x0016, B:190:0x001a, B:193:0x0027, B:195:0x002b, B:197:0x0033, B:199:0x0037, B:231:0x0118, B:233:0x011e, B:234:0x0130, B:329:0x0362, B:236:0x0136, B:238:0x013e, B:240:0x014a, B:241:0x014e, B:243:0x0154, B:245:0x0160, B:246:0x0168, B:248:0x0177, B:249:0x0189, B:255:0x019f, B:324:0x0357, B:256:0x01a0, B:258:0x01af, B:261:0x01b9, B:262:0x025a, B:264:0x025d, B:265:0x025e, B:267:0x0268, B:269:0x026e, B:322:0x0347, B:251:0x018b, B:253:0x0195, B:270:0x02ab, B:272:0x02af, B:326:0x0359, B:273:0x02b1, B:275:0x02b5, B:278:0x02c2, B:201:0x0042, B:203:0x005a, B:204:0x007d, B:206:0x0086, B:207:0x0087, B:328:0x0361, B:208:0x008c, B:210:0x0092, B:212:0x009a, B:215:0x00b0, B:217:0x00bb, B:223:0x00ee, B:225:0x00fd, B:227:0x0109, B:228:0x010f, B:279:0x02ca, B:281:0x02d2, B:282:0x02d5, B:284:0x02d9, B:287:0x02e4, B:290:0x02ed, B:292:0x02f1, B:294:0x02f7, B:295:0x02fc, B:296:0x0301, B:298:0x0307, B:300:0x030b, B:302:0x0313, B:304:0x0319, B:308:0x0321, B:310:0x0327, B:311:0x032b, B:312:0x032e, B:316:0x0336, B:319:0x033b, B:320:0x033f, B:219:0x00bf, B:222:0x00d7, B:214:0x009e, B:220:0x00d1, B:205:0x007e, B:254:0x019d, B:263:0x025b), top: B:337:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x00bf A[Catch: all -> 0x0363, TryCatch #1 {all -> 0x0363, blocks: (B:183:0x0006, B:185:0x000c, B:187:0x0012, B:188:0x0016, B:190:0x001a, B:193:0x0027, B:195:0x002b, B:197:0x0033, B:199:0x0037, B:231:0x0118, B:233:0x011e, B:234:0x0130, B:329:0x0362, B:236:0x0136, B:238:0x013e, B:240:0x014a, B:241:0x014e, B:243:0x0154, B:245:0x0160, B:246:0x0168, B:248:0x0177, B:249:0x0189, B:255:0x019f, B:324:0x0357, B:256:0x01a0, B:258:0x01af, B:261:0x01b9, B:262:0x025a, B:264:0x025d, B:265:0x025e, B:267:0x0268, B:269:0x026e, B:322:0x0347, B:251:0x018b, B:253:0x0195, B:270:0x02ab, B:272:0x02af, B:326:0x0359, B:273:0x02b1, B:275:0x02b5, B:278:0x02c2, B:201:0x0042, B:203:0x005a, B:204:0x007d, B:206:0x0086, B:207:0x0087, B:328:0x0361, B:208:0x008c, B:210:0x0092, B:212:0x009a, B:215:0x00b0, B:217:0x00bb, B:223:0x00ee, B:225:0x00fd, B:227:0x0109, B:228:0x010f, B:279:0x02ca, B:281:0x02d2, B:282:0x02d5, B:284:0x02d9, B:287:0x02e4, B:290:0x02ed, B:292:0x02f1, B:294:0x02f7, B:295:0x02fc, B:296:0x0301, B:298:0x0307, B:300:0x030b, B:302:0x0313, B:304:0x0319, B:308:0x0321, B:310:0x0327, B:311:0x032b, B:312:0x032e, B:316:0x0336, B:319:0x033b, B:320:0x033f, B:219:0x00bf, B:222:0x00d7, B:214:0x009e, B:220:0x00d1, B:205:0x007e, B:254:0x019d, B:263:0x025b), top: B:337:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x00d1 A[Catch: all -> 0x0363, TRY_LEAVE, TryCatch #1 {all -> 0x0363, blocks: (B:183:0x0006, B:185:0x000c, B:187:0x0012, B:188:0x0016, B:190:0x001a, B:193:0x0027, B:195:0x002b, B:197:0x0033, B:199:0x0037, B:231:0x0118, B:233:0x011e, B:234:0x0130, B:329:0x0362, B:236:0x0136, B:238:0x013e, B:240:0x014a, B:241:0x014e, B:243:0x0154, B:245:0x0160, B:246:0x0168, B:248:0x0177, B:249:0x0189, B:255:0x019f, B:324:0x0357, B:256:0x01a0, B:258:0x01af, B:261:0x01b9, B:262:0x025a, B:264:0x025d, B:265:0x025e, B:267:0x0268, B:269:0x026e, B:322:0x0347, B:251:0x018b, B:253:0x0195, B:270:0x02ab, B:272:0x02af, B:326:0x0359, B:273:0x02b1, B:275:0x02b5, B:278:0x02c2, B:201:0x0042, B:203:0x005a, B:204:0x007d, B:206:0x0086, B:207:0x0087, B:328:0x0361, B:208:0x008c, B:210:0x0092, B:212:0x009a, B:215:0x00b0, B:217:0x00bb, B:223:0x00ee, B:225:0x00fd, B:227:0x0109, B:228:0x010f, B:279:0x02ca, B:281:0x02d2, B:282:0x02d5, B:284:0x02d9, B:287:0x02e4, B:290:0x02ed, B:292:0x02f1, B:294:0x02f7, B:295:0x02fc, B:296:0x0301, B:298:0x0307, B:300:0x030b, B:302:0x0313, B:304:0x0319, B:308:0x0321, B:310:0x0327, B:311:0x032b, B:312:0x032e, B:316:0x0336, B:319:0x033b, B:320:0x033f, B:219:0x00bf, B:222:0x00d7, B:214:0x009e, B:220:0x00d1, B:205:0x007e, B:254:0x019d, B:263:0x025b), top: B:337:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00fd A[Catch: all -> 0x0363, TryCatch #1 {all -> 0x0363, blocks: (B:183:0x0006, B:185:0x000c, B:187:0x0012, B:188:0x0016, B:190:0x001a, B:193:0x0027, B:195:0x002b, B:197:0x0033, B:199:0x0037, B:231:0x0118, B:233:0x011e, B:234:0x0130, B:329:0x0362, B:236:0x0136, B:238:0x013e, B:240:0x014a, B:241:0x014e, B:243:0x0154, B:245:0x0160, B:246:0x0168, B:248:0x0177, B:249:0x0189, B:255:0x019f, B:324:0x0357, B:256:0x01a0, B:258:0x01af, B:261:0x01b9, B:262:0x025a, B:264:0x025d, B:265:0x025e, B:267:0x0268, B:269:0x026e, B:322:0x0347, B:251:0x018b, B:253:0x0195, B:270:0x02ab, B:272:0x02af, B:326:0x0359, B:273:0x02b1, B:275:0x02b5, B:278:0x02c2, B:201:0x0042, B:203:0x005a, B:204:0x007d, B:206:0x0086, B:207:0x0087, B:328:0x0361, B:208:0x008c, B:210:0x0092, B:212:0x009a, B:215:0x00b0, B:217:0x00bb, B:223:0x00ee, B:225:0x00fd, B:227:0x0109, B:228:0x010f, B:279:0x02ca, B:281:0x02d2, B:282:0x02d5, B:284:0x02d9, B:287:0x02e4, B:290:0x02ed, B:292:0x02f1, B:294:0x02f7, B:295:0x02fc, B:296:0x0301, B:298:0x0307, B:300:0x030b, B:302:0x0313, B:304:0x0319, B:308:0x0321, B:310:0x0327, B:311:0x032b, B:312:0x032e, B:316:0x0336, B:319:0x033b, B:320:0x033f, B:219:0x00bf, B:222:0x00d7, B:214:0x009e, B:220:0x00d1, B:205:0x007e, B:254:0x019d, B:263:0x025b), top: B:337:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x02d9 A[Catch: all -> 0x0363, TryCatch #1 {all -> 0x0363, blocks: (B:183:0x0006, B:185:0x000c, B:187:0x0012, B:188:0x0016, B:190:0x001a, B:193:0x0027, B:195:0x002b, B:197:0x0033, B:199:0x0037, B:231:0x0118, B:233:0x011e, B:234:0x0130, B:329:0x0362, B:236:0x0136, B:238:0x013e, B:240:0x014a, B:241:0x014e, B:243:0x0154, B:245:0x0160, B:246:0x0168, B:248:0x0177, B:249:0x0189, B:255:0x019f, B:324:0x0357, B:256:0x01a0, B:258:0x01af, B:261:0x01b9, B:262:0x025a, B:264:0x025d, B:265:0x025e, B:267:0x0268, B:269:0x026e, B:322:0x0347, B:251:0x018b, B:253:0x0195, B:270:0x02ab, B:272:0x02af, B:326:0x0359, B:273:0x02b1, B:275:0x02b5, B:278:0x02c2, B:201:0x0042, B:203:0x005a, B:204:0x007d, B:206:0x0086, B:207:0x0087, B:328:0x0361, B:208:0x008c, B:210:0x0092, B:212:0x009a, B:215:0x00b0, B:217:0x00bb, B:223:0x00ee, B:225:0x00fd, B:227:0x0109, B:228:0x010f, B:279:0x02ca, B:281:0x02d2, B:282:0x02d5, B:284:0x02d9, B:287:0x02e4, B:290:0x02ed, B:292:0x02f1, B:294:0x02f7, B:295:0x02fc, B:296:0x0301, B:298:0x0307, B:300:0x030b, B:302:0x0313, B:304:0x0319, B:308:0x0321, B:310:0x0327, B:311:0x032b, B:312:0x032e, B:316:0x0336, B:319:0x033b, B:320:0x033f, B:219:0x00bf, B:222:0x00d7, B:214:0x009e, B:220:0x00d1, B:205:0x007e, B:254:0x019d, B:263:0x025b), top: B:337:0x0006, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0335 A[LOOP:3: B:290:0x02ed->B:315:0x0335, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0336 A[EDGE_INSN: B:345:0x0336->B:316:0x0336 BREAK  A[LOOP:3: B:290:0x02ed->B:315:0x0335], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.THR] */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.THR] */
    /* JADX WARN: Type inference failed for: r10v11, types: [X.THR] */
    /* JADX WARN: Type inference failed for: r10v12, types: [X.THR] */
    /* JADX WARN: Type inference failed for: r10v5, types: [X.THR] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8, types: [androidx.compose.runtime.Recomposer] */
    /* JADX WARN: Type inference failed for: r10v9, types: [androidx.compose.runtime.Recomposer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.S3h, android.view.View, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.runtime.PausableMonotonicFrameClock] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:319:0x033b -> B:282:0x02d5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(AbstractC56363S3h abstractC56363S3h) {
        AndroidComposeView androidComposeView;
        Object tag;
        InterfaceC09530Lf interfaceC09530Lf;
        InterfaceC09530Lf interfaceC09530LfA0B;
        AbstractC58722TbZ abstractC58722TbZA00;
        String strA0e;
        if (abstractC56363S3h.A01 == null) {
            try {
                abstractC56363S3h.A05 = true;
                Recomposer recomposerA00 = abstractC56363S3h.A02;
                if (recomposerA00 != 0) {
                    C59874Tz5 c59874Tz5A01 = AbstractC58461THe.A01(new HTW(abstractC56363S3h, 9), -656146368, true);
                    ViewGroup.LayoutParams layoutParams = AbstractC57773Suv.A00;
                    if (T8X.A01.compareAndSet(false, true)) {
                        C43121ut c43121utA00 = AbstractC43111us.A00(C0RG.A00, 1);
                        AbstractC42681u7.A02(null, null, new C22389Akp((InterfaceC09350Kg) null, c43121utA00), AbstractC42831uN.A02((InterfaceC09530Lf) C44063Kq2.A0B.getValue()), 3);
                        U3P u3pA00 = U3P.A00(c43121utA00, 37);
                        synchronized (TWG.A08) {
                            try {
                                TWG.A03 = AbstractC12100Xa.A0f(u3pA00, TWG.A03);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        TWG.A0A(TWG.A09);
                    }
                    if (abstractC56363S3h.getChildCount() <= 0) {
                        View childAt = abstractC56363S3h.getChildAt(0);
                        if (!(childAt instanceof AndroidComposeView) || (androidComposeView = (AndroidComposeView) childAt) == null) {
                        }
                        tag = androidComposeView.getTag(R.id._name_removed__res_0x7f0b18b2);
                        if (!(tag instanceof C58603TZb) || (c58603TZb = (C58603TZb) tag) == null) {
                            C58734Tbl c58734Tbl = androidComposeView.A0g;
                            TZZ tzz = new TZZ();
                            tzz.A01 = c58734Tbl;
                            tzz.A02 = AnonymousClass001.A0t();
                            tzz.A00 = c58734Tbl;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C58604TZc c58604TZc = new C58604TZc(tzz, recomposerA00);
                            C58603TZb c58603TZb = new C58603TZb();
                            c58603TZb.A01 = androidComposeView;
                            c58603TZb.A00 = c58604TZc;
                            c58603TZb.A03 = AbstractC57771Sut.A00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            androidComposeView.setTag(R.id._name_removed__res_0x7f0b18b2, c58603TZb);
                        }
                        c58603TZb.Cxg(c59874Tz5A01);
                        interfaceC09530Lf = androidComposeView.A06;
                        interfaceC09530LfA0B = recomposerA00.A0B();
                        if (!C24750yX.areEqual(interfaceC09530Lf, interfaceC09530LfA0B)) {
                            androidComposeView.A06 = interfaceC09530LfA0B;
                            ?? r2 = androidComposeView.A0g.A0a.A03;
                            if (r2 instanceof SuspendingPointerInputModifierNode) {
                                ((SuspendingPointerInputModifierNode) r2).Cs2();
                            }
                            AbstractC58722TbZ abstractC58722TbZA03 = r2.A03;
                            if (abstractC58722TbZA03.A09) {
                                C59779TxW c59779TxWA01 = C59779TxW.A01();
                                AbstractC58722TbZ abstractC58722TbZ = abstractC58722TbZA03.A02;
                                if (abstractC58722TbZ != null) {
                                    c59779TxWA01.A0E(abstractC58722TbZ);
                                } else {
                                    TVU.A06(c59779TxWA01, abstractC58722TbZA03);
                                }
                                int i = c59779TxWA01.A00;
                                if (i != 0) {
                                    abstractC58722TbZA03 = C59779TxW.A03(c59779TxWA01, i);
                                    if ((abstractC58722TbZA03.A00 & 16) != 0) {
                                        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZA03;
                                        do {
                                            if ((abstractC58722TbZ2.A01 & 16) != 0) {
                                                AbstractC56408S5c abstractC56408S5c = abstractC58722TbZ2;
                                                C59779TxW c59779TxWA012 = null;
                                                while (true) {
                                                    if (!(abstractC56408S5c instanceof InterfaceC60170UCa)) {
                                                        if ((abstractC56408S5c.A01 & 16) != 0 && (abstractC56408S5c instanceof AbstractC56408S5c)) {
                                                            AbstractC58722TbZ abstractC58722TbZ3 = abstractC56408S5c.A00;
                                                            int i2 = 0;
                                                            c59779TxWA012 = c59779TxWA012;
                                                            abstractC58722TbZA00 = abstractC56408S5c;
                                                            while (abstractC58722TbZ3 != null) {
                                                                if ((abstractC58722TbZ3.A01 & 16) != 0) {
                                                                    i2++;
                                                                    c59779TxWA012 = c59779TxWA012;
                                                                    if (i2 == 1) {
                                                                        abstractC58722TbZA00 = abstractC58722TbZ3;
                                                                    } else {
                                                                        if (c59779TxWA012 == null) {
                                                                            c59779TxWA012 = C59779TxW.A01();
                                                                        }
                                                                        if (abstractC58722TbZA00 != null) {
                                                                            c59779TxWA012.A0E(abstractC58722TbZA00);
                                                                            abstractC58722TbZA00 = null;
                                                                        }
                                                                        c59779TxWA012.A0E(abstractC58722TbZ3);
                                                                    }
                                                                }
                                                                abstractC58722TbZ3 = abstractC58722TbZ3.A02;
                                                                c59779TxWA012 = c59779TxWA012;
                                                                abstractC58722TbZA00 = abstractC58722TbZA00;
                                                            }
                                                            if (i2 != 1) {
                                                            }
                                                            if (abstractC58722TbZA00 != null) {
                                                                break;
                                                            }
                                                            c59779TxWA012 = c59779TxWA012;
                                                            abstractC56408S5c = abstractC58722TbZA00;
                                                        }
                                                    } else {
                                                        InterfaceC60170UCa interfaceC60170UCa = (InterfaceC60170UCa) abstractC56408S5c;
                                                        if (interfaceC60170UCa instanceof SuspendingPointerInputModifierNode) {
                                                            ((SuspendingPointerInputModifierNode) interfaceC60170UCa).Cs2();
                                                        }
                                                    }
                                                    abstractC58722TbZA00 = TVU.A00(c59779TxWA012);
                                                    if (abstractC58722TbZA00 != null) {
                                                    }
                                                }
                                            }
                                            abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                                        } while (abstractC58722TbZ2 != null);
                                    }
                                    TVU.A06(c59779TxWA01, abstractC58722TbZA03);
                                    int i3 = c59779TxWA01.A00;
                                    if (i3 != 0) {
                                    }
                                }
                            } else {
                                strA0e = "visitSubtreeIf called on an unattached node";
                            }
                        }
                        abstractC56363S3h.A01 = c58603TZb;
                        return;
                    }
                    abstractC56363S3h.removeAllViews();
                    androidComposeView = new AndroidComposeView(abstractC56363S3h.getContext(), recomposerA00.A0B());
                    abstractC56363S3h.addView(androidComposeView, AbstractC57773Suv.A00);
                    tag = androidComposeView.getTag(R.id._name_removed__res_0x7f0b18b2);
                    if (!(tag instanceof C58603TZb)) {
                        C58734Tbl c58734Tbl2 = androidComposeView.A0g;
                        TZZ tzz2 = new TZZ();
                        tzz2.A01 = c58734Tbl2;
                        tzz2.A02 = AnonymousClass001.A0t();
                        tzz2.A00 = c58734Tbl2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C58604TZc c58604TZc2 = new C58604TZc(tzz2, recomposerA00);
                        C58603TZb c58603TZb2 = new C58603TZb();
                        c58603TZb2.A01 = androidComposeView;
                        c58603TZb2.A00 = c58604TZc2;
                        c58603TZb2.A03 = AbstractC57771Sut.A00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        androidComposeView.setTag(R.id._name_removed__res_0x7f0b18b2, c58603TZb2);
                        c58603TZb2.Cxg(c59874Tz5A01);
                        interfaceC09530Lf = androidComposeView.A06;
                        interfaceC09530LfA0B = recomposerA00.A0B();
                        if (!C24750yX.areEqual(interfaceC09530Lf, interfaceC09530LfA0B)) {
                        }
                        abstractC56363S3h.A01 = c58603TZb2;
                        return;
                    }
                } else {
                    recomposerA00 = AbstractC58483TIu.A00(abstractC56363S3h);
                    if (recomposerA00 == 0) {
                        Object parent = abstractC56363S3h.getParent();
                        while (true) {
                            if (!(parent instanceof View)) {
                                break;
                            }
                            View view = (View) parent;
                            recomposerA00 = AbstractC58483TIu.A00(view);
                            parent = view.getParent();
                            if (recomposerA00 != 0) {
                                break;
                            }
                        }
                        if (((recomposerA00 instanceof Recomposer) || AbstractC56224RyX.A0E(recomposerA00.A0L) > 0) && recomposerA00 != 0) {
                            abstractC56363S3h.A03 = AbstractC93734aB.A1C(recomposerA00);
                        }
                        C59874Tz5 c59874Tz5A012 = AbstractC58461THe.A01(new HTW(abstractC56363S3h, 9), -656146368, true);
                        ViewGroup.LayoutParams layoutParams2 = AbstractC57773Suv.A00;
                        if (T8X.A01.compareAndSet(false, true)) {
                        }
                        if (abstractC56363S3h.getChildCount() <= 0) {
                        }
                        androidComposeView = new AndroidComposeView(abstractC56363S3h.getContext(), recomposerA00.A0B());
                        abstractC56363S3h.addView(androidComposeView, AbstractC57773Suv.A00);
                        tag = androidComposeView.getTag(R.id._name_removed__res_0x7f0b18b2);
                        if (!(tag instanceof C58603TZb)) {
                        }
                    } else if (recomposerA00 instanceof Recomposer) {
                        abstractC56363S3h.A03 = AbstractC93734aB.A1C(recomposerA00);
                        C59874Tz5 c59874Tz5A0122 = AbstractC58461THe.A01(new HTW(abstractC56363S3h, 9), -656146368, true);
                        ViewGroup.LayoutParams layoutParams22 = AbstractC57773Suv.A00;
                        if (T8X.A01.compareAndSet(false, true)) {
                        }
                        if (abstractC56363S3h.getChildCount() <= 0) {
                        }
                        androidComposeView = new AndroidComposeView(abstractC56363S3h.getContext(), recomposerA00.A0B());
                        abstractC56363S3h.addView(androidComposeView, AbstractC57773Suv.A00);
                        tag = androidComposeView.getTag(R.id._name_removed__res_0x7f0b18b2);
                        if (!(tag instanceof C58603TZb)) {
                        }
                    } else {
                        abstractC56363S3h.A03 = AbstractC93734aB.A1C(recomposerA00);
                        C59874Tz5 c59874Tz5A01222 = AbstractC58461THe.A01(new HTW(abstractC56363S3h, 9), -656146368, true);
                        ViewGroup.LayoutParams layoutParams222 = AbstractC57773Suv.A00;
                        if (T8X.A01.compareAndSet(false, true)) {
                        }
                        if (abstractC56363S3h.getChildCount() <= 0) {
                        }
                        androidComposeView = new AndroidComposeView(abstractC56363S3h.getContext(), recomposerA00.A0B());
                        abstractC56363S3h.addView(androidComposeView, AbstractC57773Suv.A00);
                        tag = androidComposeView.getTag(R.id._name_removed__res_0x7f0b18b2);
                        if (!(tag instanceof C58603TZb)) {
                        }
                    }
                }
                AbstractC58463THh.A01(strA0e);
            } finally {
                abstractC56363S3h.A05 = false;
            }
        }
    }

    public final void A02() {
        U96 u96 = this.A01;
        if (u96 != null) {
            u96.dispose();
        }
        this.A01 = null;
        requestLayout();
    }

    public void A03(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(childAt.getMeasuredWidth() + getPaddingLeft() + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    public void A04(InterfaceC10960Sg interfaceC10960Sg, int i) {
        if (this instanceof S82) {
            interfaceC10960Sg.DCf(1293592863);
            AbstractC56224RyX.A1L(interfaceC10960Sg, (Function2) ((S82) this).A01.getValue(), 0);
            C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
            return;
        }
        S83 s83 = (S83) this;
        interfaceC10960Sg.DCg(420213850);
        int iA07 = (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, s83) | i : i;
        if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA07, AbstractC93754aD.A1U(iA07 & 3, 2))) {
            Function2 function2 = (Function2) s83.A01.getValue();
            if (function2 == null) {
                interfaceC10960Sg.DCf(-1238798753);
            } else {
                interfaceC10960Sg.DCf(98586082);
                AbstractC56224RyX.A1L(interfaceC10960Sg, function2, 0);
            }
            C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
        } else {
            interfaceC10960Sg.DB8();
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new E42(i, 0, s83));
        }
    }

    public final void A05(THR thr) {
        if (this.A02 != thr) {
            this.A02 = thr;
            if (thr != null) {
                this.A03 = null;
            }
            U96 u96 = this.A01;
            if (u96 != null) {
                u96.dispose();
                this.A01 = null;
                if (isAttachedToWindow()) {
                    A01(this);
                }
            }
        }
    }

    public void A06(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public boolean A07() {
        return this instanceof S82 ? ((S82) this).A02 : ((S83) this).A00;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        A00();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        A00();
        return super.addViewInLayout(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
        return !this.A06 || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1154412312);
        super.onAttachedToWindow();
        IBinder windowToken = getWindowToken();
        if (this.A00 != windowToken) {
            this.A00 = windowToken;
            this.A03 = null;
        }
        if (A07()) {
            A01(this);
        }
        C0DX.A0C(-2031975127, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        A06(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        A01(this);
        A03(i, i2);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.A06 = true;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        A00();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        A00();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        A00();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        A00();
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        A00();
        super.addView(view, layoutParams);
    }
}
