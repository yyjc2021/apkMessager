package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.facebook.systrace.Systrace;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* renamed from: X.Hdw */
/* loaded from: classes8.dex */
public final class HandlerC36827Hdw extends Handler {

    /* renamed from: $t */
    public final int f2178$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC36827Hdw(Looper looper, Object obj, int i) {
        super(looper);
        this.f2178$t = i;
        this.A00 = obj;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws NoSuchMethodException, SecurityException {
        ArrayList arrayListA0r;
        Object obj;
        C40870JVw c40870JVw;
        List listA0u;
        boolean zContains;
        switch (this.f2178$t) {
            case 0:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) message.obj;
                C36821Hdp c36821Hdp = (C36821Hdp) this.A00;
                HTZ htz = c36821Hdp.A03;
                C36443HSz c36443HSz = new C36443HSz();
                C118825ig c118825ig = c36821Hdp.A02;
                c36443HSz.A02(c118825ig);
                AbstractC36766Hcw.A03(htz, c118825ig, c36443HSz, interfaceC44543KyP);
                return;
            case 1:
                super.handleMessage(message);
                DialogC37896Hzm dialogC37896Hzm = (DialogC37896Hzm) this.A00;
                int progress = dialogC37896Hzm.A09.getProgress();
                int max = dialogC37896Hzm.A09.getMax();
                String str = dialogC37896Hzm.A0D;
                if (str != null) {
                    dialogC37896Hzm.A0B.setText(String.format(str, AnonymousClass001.A1a(Integer.valueOf(progress), max)));
                } else {
                    dialogC37896Hzm.A0B.setText("");
                }
                NumberFormat numberFormat = dialogC37896Hzm.A0E;
                if (numberFormat == null) {
                    dialogC37896Hzm.A0C.setText("");
                    return;
                }
                SpannableString spannableStringA0d = AbstractC36435HSq.A0d(numberFormat.format(progress / max));
                AbstractC36440HSv.A0v(spannableStringA0d, new StyleSpan(1));
                dialogC37896Hzm.A0C.setText(spannableStringA0d);
                return;
            case 2:
                if (message.what == 1) {
                    LT4.A0M((LT4) this.A00);
                    return;
                }
                return;
            default:
                C24750yX.A0G(message, 0);
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                C40229J5s c40229J5s = (C40229J5s) this.A00;
                List list = c40229J5s.A02;
                synchronized (list) {
                    arrayListA0r = C18O.A0r(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA0r.add(it.next());
                    }
                    list.clear();
                }
                Iterator it2 = arrayListA0r.iterator();
                while (it2.hasNext()) {
                    Class<?> cls = it2.next().getClass();
                    String strA0k = AbstractC10760Rg.A0k("BaseIgEventBus.dispatchEvent(<cls>", cls.getName(), "</cls>)");
                    if (Systrace.A0F(1L)) {
                        AbstractC19600oL.A01(strA0k);
                    }
                    try {
                        synchronized (c40229J5s) {
                            try {
                                obj = c40229J5s.A05.get(cls);
                            } finally {
                            }
                        }
                        Collection collection = (Collection) obj;
                        if (collection != null && !collection.isEmpty()) {
                            synchronized (obj) {
                                try {
                                    c40870JVw = c40229J5s.A01;
                                    synchronized (c40870JVw) {
                                        if (collection.size() > 8) {
                                            listA0u = AnonymousClass001.A0v(collection);
                                        } else {
                                            Queue queue = c40870JVw.A00;
                                            if (queue.isEmpty()) {
                                                listA0u = AnonymousClass001.A0u(8);
                                            } else {
                                                listA0u = (List) queue.remove();
                                                if (listA0u == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                            }
                                            if (!listA0u.isEmpty()) {
                                                throw AnonymousClass001.A0P("recycled list has entries");
                                            }
                                            listA0u.addAll(collection);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            try {
                                Iterator it3 = listA0u.iterator();
                                while (it3.hasNext()) {
                                    it3.next();
                                    synchronized (obj) {
                                        try {
                                            zContains = ((Set) obj).contains(null);
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    if (zContains) {
                                        C24750yX.A0K(null, "null cannot be cast to non-null type com.instagram.common.eventbus.IgEventListener<EventType of com.instagram.common.eventbus.BaseIgEventBus.dispatchEvent>");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                c40870JVw.A00(listA0u);
                            } catch (Throwable th3) {
                                c40870JVw.A00(listA0u);
                                throw th3;
                            }
                        }
                    } finally {
                        AbstractC36438HSt.A12();
                    }
                }
                return;
        }
    }

    public HandlerC36827Hdw(Object obj, int i) {
        this.f2178$t = i;
        this.A00 = obj;
    }
}
