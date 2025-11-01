package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8an */
/* loaded from: classes5.dex */
public final class C178768an {
    public final C178778ao A00;

    public C178768an(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, InterfaceC165037nE interfaceC165037nE, InterfaceC21989Adm interfaceC21989Adm, C181488gO c181488gO, Capabilities capabilities, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C178778ao(context, c0x0, fbUserSession, abstractC90674Kz, interfaceC187048r6, interfaceC165037nE, interfaceC21989Adm, c181488gO, capabilities);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.8Wp.<init>(android.content.Context, com.facebook.auth.usersession.FbUserSession, com.facebook.messaging.communitymessaging.plugins.multireact.reactiondecoration.MultiReactPillDecoration, X.8VR, com.google.common.collect.ImmutableMap):void, class status: NOT_LOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1116)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    /* JADX WARN: Removed duplicated region for block: B:195:0x018a A[Catch: all -> 0x0498, TRY_LEAVE, TryCatch #2 {all -> 0x0498, blocks: (B:162:0x0019, B:164:0x0021, B:167:0x0029, B:169:0x002f, B:170:0x0031, B:172:0x0037, B:173:0x0039, B:174:0x003b, B:176:0x004a, B:190:0x0174, B:192:0x017e, B:272:0x0445, B:274:0x044f, B:275:0x0455, B:193:0x0184, B:195:0x018a, B:247:0x0330, B:249:0x033a, B:269:0x043a, B:250:0x0340, B:252:0x0346, B:276:0x0456, B:278:0x0460, B:279:0x0466, B:281:0x0470, B:284:0x0478, B:286:0x047e, B:287:0x0480, B:289:0x0486, B:290:0x0488, B:292:0x048c, B:177:0x0056, B:182:0x0161, B:184:0x016b, B:185:0x016e, B:187:0x0170, B:196:0x0196, B:243:0x0322, B:245:0x032c, B:246:0x032f, B:267:0x0438, B:253:0x0352, B:255:0x038a, B:256:0x0392, B:261:0x03a2, B:262:0x03e3, B:265:0x03e9), top: B:299:0x0019, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02d4 A[Catch: all -> 0x032b, TryCatch #6 {all -> 0x032b, blocks: (B:197:0x0198, B:199:0x01ac, B:201:0x01ba, B:203:0x01be, B:204:0x01c2, B:206:0x01c8, B:208:0x01d0, B:209:0x0219, B:225:0x0296, B:226:0x029a, B:227:0x029b, B:229:0x02c2, B:231:0x02c6, B:234:0x02ce, B:236:0x02d4, B:238:0x02d8, B:240:0x02dc, B:241:0x02f6, B:210:0x021d, B:211:0x0242, B:213:0x0248, B:215:0x025a, B:217:0x0266, B:218:0x026a, B:220:0x0270, B:223:0x0280, B:224:0x0293), top: B:304:0x0198 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x033a A[Catch: all -> 0x0498, TryCatch #2 {all -> 0x0498, blocks: (B:162:0x0019, B:164:0x0021, B:167:0x0029, B:169:0x002f, B:170:0x0031, B:172:0x0037, B:173:0x0039, B:174:0x003b, B:176:0x004a, B:190:0x0174, B:192:0x017e, B:272:0x0445, B:274:0x044f, B:275:0x0455, B:193:0x0184, B:195:0x018a, B:247:0x0330, B:249:0x033a, B:269:0x043a, B:250:0x0340, B:252:0x0346, B:276:0x0456, B:278:0x0460, B:279:0x0466, B:281:0x0470, B:284:0x0478, B:286:0x047e, B:287:0x0480, B:289:0x0486, B:290:0x0488, B:292:0x048c, B:177:0x0056, B:182:0x0161, B:184:0x016b, B:185:0x016e, B:187:0x0170, B:196:0x0196, B:243:0x0322, B:245:0x032c, B:246:0x032f, B:267:0x0438, B:253:0x0352, B:255:0x038a, B:256:0x0392, B:261:0x03a2, B:262:0x03e3, B:265:0x03e9), top: B:299:0x0019, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0346 A[Catch: all -> 0x0498, TRY_LEAVE, TryCatch #2 {all -> 0x0498, blocks: (B:162:0x0019, B:164:0x0021, B:167:0x0029, B:169:0x002f, B:170:0x0031, B:172:0x0037, B:173:0x0039, B:174:0x003b, B:176:0x004a, B:190:0x0174, B:192:0x017e, B:272:0x0445, B:274:0x044f, B:275:0x0455, B:193:0x0184, B:195:0x018a, B:247:0x0330, B:249:0x033a, B:269:0x043a, B:250:0x0340, B:252:0x0346, B:276:0x0456, B:278:0x0460, B:279:0x0466, B:281:0x0470, B:284:0x0478, B:286:0x047e, B:287:0x0480, B:289:0x0486, B:290:0x0488, B:292:0x048c, B:177:0x0056, B:182:0x0161, B:184:0x016b, B:185:0x016e, B:187:0x0170, B:196:0x0196, B:243:0x0322, B:245:0x032c, B:246:0x032f, B:267:0x0438, B:253:0x0352, B:255:0x038a, B:256:0x0392, B:261:0x03a2, B:262:0x03e3, B:265:0x03e9), top: B:299:0x0019, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0470 A[Catch: all -> 0x0498, TryCatch #2 {all -> 0x0498, blocks: (B:162:0x0019, B:164:0x0021, B:167:0x0029, B:169:0x002f, B:170:0x0031, B:172:0x0037, B:173:0x0039, B:174:0x003b, B:176:0x004a, B:190:0x0174, B:192:0x017e, B:272:0x0445, B:274:0x044f, B:275:0x0455, B:193:0x0184, B:195:0x018a, B:247:0x0330, B:249:0x033a, B:269:0x043a, B:250:0x0340, B:252:0x0346, B:276:0x0456, B:278:0x0460, B:279:0x0466, B:281:0x0470, B:284:0x0478, B:286:0x047e, B:287:0x0480, B:289:0x0486, B:290:0x0488, B:292:0x048c, B:177:0x0056, B:182:0x0161, B:184:0x016b, B:185:0x016e, B:187:0x0170, B:196:0x0196, B:243:0x0322, B:245:0x032c, B:246:0x032f, B:267:0x0438, B:253:0x0352, B:255:0x038a, B:256:0x0392, B:261:0x03a2, B:262:0x03e3, B:265:0x03e9), top: B:299:0x0019, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x048c A[Catch: all -> 0x0498, LOOP:3: B:279:0x0466->B:292:0x048c, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x0498, blocks: (B:162:0x0019, B:164:0x0021, B:167:0x0029, B:169:0x002f, B:170:0x0031, B:172:0x0037, B:173:0x0039, B:174:0x003b, B:176:0x004a, B:190:0x0174, B:192:0x017e, B:272:0x0445, B:274:0x044f, B:275:0x0455, B:193:0x0184, B:195:0x018a, B:247:0x0330, B:249:0x033a, B:269:0x043a, B:250:0x0340, B:252:0x0346, B:276:0x0456, B:278:0x0460, B:279:0x0466, B:281:0x0470, B:284:0x0478, B:286:0x047e, B:287:0x0480, B:289:0x0486, B:290:0x0488, B:292:0x048c, B:177:0x0056, B:182:0x0161, B:184:0x016b, B:185:0x016e, B:187:0x0170, B:196:0x0196, B:243:0x0322, B:245:0x032c, B:246:0x032f, B:267:0x0438, B:253:0x0352, B:255:0x038a, B:256:0x0392, B:261:0x03a2, B:262:0x03e3, B:265:0x03e9), top: B:299:0x0019, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0494 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.util.ArrayList A00(p000X.C41681s6 r37) {
        /*
            Method dump skipped, instructions count: 1181
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C178768an.A00(X.1s6):java.util.ArrayList");
    }
}
