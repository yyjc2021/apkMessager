package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.8A8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8A8 implements InterfaceC30531Og {
    public final C130036Ac A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final C130046Ad A03;
    public final Set A04;

    public C8A8(FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1I(fbUserSession, threadKey);
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A04 = AbstractC165607oQ.A1B();
        this.A00 = ((C130026Ab) C1C7.A05(fbUserSession, 68488)).A00(threadKey);
        this.A03 = (C130046Ad) C1C7.A05(fbUserSession, 69469);
    }

    private final List A00(InterfaceC164647mX interfaceC164647mX) throws ParseException {
        String string;
        int iA00;
        Date time;
        Calendar calendar;
        int i;
        int i2;
        Object next;
        int iA002;
        Calendar calendar2;
        int i3;
        Date time2;
        int i4;
        Object next2;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (AbstractC165607oQ.A1Z(interfaceC164647mX)) {
            Set set = this.A04;
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
            String str = abstractC187088rA.A08;
            if (!set.contains(str)) {
                set.add(str);
                CharSequence charSequenceA00 = AbstractC170677xz.A00(interfaceC164647mX);
                if (charSequenceA00 != null && (string = charSequenceA00.toString()) != null && string.length() >= C18N.A08(C1CO.A03(), 72623211166565674L)) {
                    Map map = C8A9.A01;
                    List list = (List) map.get(string);
                    List<C8AB> list2 = list;
                    if (list == null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        LinkedHashSet<C03R> linkedHashSetA1B = AbstractC165607oQ.A1B();
                        Iterator it = ((List) C8A9.A02.getValue()).iterator();
                        while (it.hasNext()) {
                            Matcher matcher = ((Pattern) it.next()).matcher(string);
                            while (matcher.find()) {
                                C03R c03rA0y = C18O.A0y(Integer.valueOf(matcher.start()), matcher.end());
                                if (!(linkedHashSetA1B instanceof Collection) || !linkedHashSetA1B.isEmpty()) {
                                    for (C03R c03r : linkedHashSetA1B) {
                                        if (AnonymousClass001.A01(c03rA0y.first) >= AnonymousClass001.A01(c03r.second) || AnonymousClass001.A01(c03rA0y.second) <= AnonymousClass001.A01(c03r.first)) {
                                        }
                                    }
                                }
                                String strGroup = matcher.group();
                                C24750yX.A0C(strGroup);
                                C8AD c8ad = new C8AD();
                                c8ad.A00 = strGroup;
                                c8ad.A01 = c03rA0y;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c8ad);
                                linkedHashSetA1B.add(c03rA0y);
                            }
                        }
                        boolean zIsEmpty = arrayListA0t.isEmpty();
                        List listA07 = arrayListA0t;
                        if (zIsEmpty) {
                            listA07 = C24750yX.A07(C8AC.A00);
                        }
                        map.put(string, listA07);
                        list2 = listA07;
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (C8AB c8ab : list2) {
                        if (c8ab instanceof C8AD) {
                            C8AD c8ad2 = (C8AD) c8ab;
                            String str2 = c8ad2.A00;
                            Date date = new Date(abstractC187088rA.A02);
                            Date date2 = null;
                            if (str2 != null && str2.length() != 0) {
                                String strA04 = C24750yX.A04(str2);
                                if (!AbstractC18130li.A0V(strA04, "today", false)) {
                                    if (AbstractC18130li.A0V(strA04, "tomorrow", false)) {
                                        iA00 = 1;
                                        calendar = Calendar.getInstance();
                                        calendar.setTime(date);
                                        i = 5;
                                        calendar.add(i, iA00);
                                        time = calendar.getTime();
                                        C24750yX.A0C(time);
                                        date = time;
                                    } else if (AbstractC18130li.A0V(strA04, "yesterday", false)) {
                                        iA00 = -1;
                                        calendar = Calendar.getInstance();
                                        calendar.setTime(date);
                                        i = 5;
                                        calendar.add(i, iA00);
                                        time = calendar.getTime();
                                        C24750yX.A0C(time);
                                        date = time;
                                    } else {
                                        if (AbstractC18130li.A0V(strA04, "tonight", false)) {
                                            i2 = 18;
                                        } else if (AbstractC18130li.A0V(strA04, "end of day", false) || AbstractC18130li.A0V(strA04, "eod", false)) {
                                            i2 = 17;
                                        } else {
                                            if (AbstractC18130li.A0V(strA04, "end of week", false)) {
                                                Calendar calendar3 = Calendar.getInstance();
                                                calendar3.setTime(date);
                                                calendar3.add(5, ((6 - calendar3.get(7)) + 7) % 7);
                                                time2 = calendar3.getTime();
                                                C24750yX.A0C(time2);
                                                i4 = 17;
                                            } else {
                                                Map map2 = A4Q.A01;
                                                Set setKeySet = map2.keySet();
                                                boolean z = false;
                                                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                                    Iterator it2 = setKeySet.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            break;
                                                        }
                                                        if (AbstractC18130li.A0V(strA04, AnonymousClass001.A0h(it2), false)) {
                                                            z = true;
                                                            break;
                                                        }
                                                    }
                                                }
                                                if (z) {
                                                    Iterator itA12 = AnonymousClass001.A12(map2);
                                                    do {
                                                        next2 = null;
                                                        if (!itA12.hasNext()) {
                                                            break;
                                                        }
                                                        next2 = itA12.next();
                                                    } while (!AbstractC18130li.A0V(strA04, (CharSequence) ((Map.Entry) next2).getKey(), false));
                                                    Map.Entry entry = (Map.Entry) next2;
                                                    if (entry != null) {
                                                        int iA01 = AnonymousClass001.A01(entry.getValue());
                                                        calendar2 = Calendar.getInstance();
                                                        calendar2.setTime(date);
                                                        int i5 = calendar2.get(7);
                                                        if (AbstractC18130li.A0V(strA04, "last", false)) {
                                                            int i6 = i5 - iA01;
                                                            iA002 = -i6;
                                                            if (i6 <= 0) {
                                                                iA002 -= 7;
                                                            }
                                                        } else {
                                                            iA002 = iA01 - i5;
                                                            if (AbstractC18130li.A0V(strA04, "next", false) || iA002 < 0) {
                                                                iA002 += 7;
                                                            }
                                                        }
                                                        i3 = 5;
                                                        calendar2.add(i3, iA002);
                                                        time2 = calendar2.getTime();
                                                        C24750yX.A0C(time2);
                                                        i4 = 9;
                                                    }
                                                } else if (!AbstractC18130li.A0V(strA04, "this week", false)) {
                                                    if (AbstractC18130li.A0V(strA04, "next week", false)) {
                                                        iA00 = 1;
                                                        calendar = Calendar.getInstance();
                                                        calendar.setTime(date);
                                                        i = 3;
                                                    } else {
                                                        if (!AbstractC18130li.A0V(strA04, "this month", false)) {
                                                            if (AbstractC18130li.A0V(strA04, "next month", false)) {
                                                                iA00 = 1;
                                                                calendar = Calendar.getInstance();
                                                                calendar.setTime(date);
                                                                i = 2;
                                                            } else if (new C03L(AbstractC10760Rg.A0k(".*in\\s+(\\d+|", "one|two|three|four|five|six|seven|eight|nine|ten|eleven|twelve", ")\\s+(hour|hours).*")).A08(strA04)) {
                                                                iA00 = A4Q.A00(strA04);
                                                                calendar = Calendar.getInstance();
                                                                calendar.setTime(date);
                                                                i = 11;
                                                            } else if (new C03L(AbstractC10760Rg.A0k(".*in\\s+(\\d+|", "one|two|three|four|five|six|seven|eight|nine|ten|eleven|twelve", ")\\s+(day|days).*")).A08(strA04)) {
                                                                iA002 = A4Q.A00(strA04);
                                                                calendar2 = Calendar.getInstance();
                                                                calendar2.setTime(date);
                                                                i3 = 5;
                                                                calendar2.add(i3, iA002);
                                                                time2 = calendar2.getTime();
                                                                C24750yX.A0C(time2);
                                                                i4 = 9;
                                                            } else if (new C03L(AbstractC10760Rg.A0k(".*in\\s+(\\d+|", "one|two|three|four|five|six|seven|eight|nine|ten|eleven|twelve", ")\\s+(week|weeks).*")).A08(strA04)) {
                                                                iA002 = A4Q.A00(strA04);
                                                                calendar2 = Calendar.getInstance();
                                                                calendar2.setTime(date);
                                                                i3 = 3;
                                                                calendar2.add(i3, iA002);
                                                                time2 = calendar2.getTime();
                                                                C24750yX.A0C(time2);
                                                                i4 = 9;
                                                            } else {
                                                                if (new C03L("\\d{1,2}/\\d{1,2}/\\d{4}").A08(strA04)) {
                                                                    time = null;
                                                                    try {
                                                                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("M/d/yyyy", Locale.US);
                                                                        simpleDateFormat.setLenient(false);
                                                                        Date date3 = simpleDateFormat.parse(strA04);
                                                                        if (date3 != null) {
                                                                            time = A4Q.A01(date3, 9);
                                                                        }
                                                                    } catch (ParseException | Exception unused) {
                                                                    }
                                                                } else if (new C03L("\\d{4}-\\d{2}-\\d{2}").A08(strA04)) {
                                                                    time = null;
                                                                    SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(C18M.A00(617), Locale.US);
                                                                    simpleDateFormat2.setLenient(false);
                                                                    Date date4 = simpleDateFormat2.parse(strA04);
                                                                    if (date4 != null) {
                                                                        time = A4Q.A01(date4, 9);
                                                                    }
                                                                } else {
                                                                    Map map3 = A4Q.A00;
                                                                    Set setKeySet2 = map3.keySet();
                                                                    boolean z2 = false;
                                                                    if (!(setKeySet2 instanceof Collection) || !setKeySet2.isEmpty()) {
                                                                        Iterator it3 = setKeySet2.iterator();
                                                                        while (true) {
                                                                            if (!it3.hasNext()) {
                                                                                break;
                                                                            }
                                                                            if (AbstractC18130li.A0V(strA04, AnonymousClass001.A0h(it3), false)) {
                                                                                if (new C03L("\\d{1,2}").A07(strA04)) {
                                                                                    z2 = true;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (z2) {
                                                                        Iterator itA122 = AnonymousClass001.A12(map3);
                                                                        while (true) {
                                                                            time = null;
                                                                            if (!itA122.hasNext()) {
                                                                                next = null;
                                                                                break;
                                                                            }
                                                                            next = itA122.next();
                                                                            if (AbstractC18130li.A0V(strA04, (CharSequence) ((Map.Entry) next).getKey(), false)) {
                                                                                break;
                                                                            }
                                                                        }
                                                                        Map.Entry entry2 = (Map.Entry) next;
                                                                        if (entry2 != null) {
                                                                            int iA012 = AnonymousClass001.A01(entry2.getValue());
                                                                            C10610Qo c10610QoA00 = C03L.A00(strA04, new C03L("\\d{1,2}"));
                                                                            if (c10610QoA00 != null) {
                                                                                Integer numA0e = AbstractC18180ln.A0e(c10610QoA00.A00());
                                                                                if (numA0e != null) {
                                                                                    int iIntValue = numA0e.intValue();
                                                                                    Calendar calendar4 = Calendar.getInstance();
                                                                                    calendar4.setTime(date);
                                                                                    calendar4.set(1, calendar4.get(1));
                                                                                    calendar4.set(2, iA012);
                                                                                    calendar4.set(5, iIntValue);
                                                                                    Date time3 = calendar4.getTime();
                                                                                    C24750yX.A0C(time3);
                                                                                    time = A4Q.A01(time3, 9);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        date = null;
                                                                    }
                                                                }
                                                                date = time;
                                                            }
                                                        }
                                                        iA00 = 1;
                                                        calendar = Calendar.getInstance();
                                                        calendar.setTime(date);
                                                        i = 5;
                                                    }
                                                    calendar.add(i, iA00);
                                                    time = calendar.getTime();
                                                    C24750yX.A0C(time);
                                                }
                                                date = time;
                                            }
                                            time = A4Q.A01(time2, i4);
                                            date = time;
                                        }
                                        date = A4Q.A01(date, i2);
                                    }
                                }
                                date2 = date;
                            }
                            arrayListA0t2.add(new ContextualMessageEntity(C0RG.A00, date2, c8ad2.A01));
                        }
                    }
                    return arrayListA0t2;
                }
            }
        }
        return C17700kr.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c A[ORIG_RETURN, RETURN] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) throws ParseException {
        List<InterfaceC164647mX> listA07;
        LinkedHashMap linkedHashMap;
        Object value;
        LinkedHashMap linkedHashMapA04;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode == -1604835060) {
            if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent")) {
                OnSendingMessageSent onSendingMessageSent = (OnSendingMessageSent) interfaceC872644c;
                C24750yX.A0G(onSendingMessageSent, 0);
                listA07 = C24750yX.A07(onSendingMessageSent.A01);
                linkedHashMap = new LinkedHashMap();
                while (r4.hasNext()) {
                }
                if (linkedHashMap.isEmpty()) {
                }
            }
            throw C18P.A0c(str);
        }
        if (iHashCode == 540395578) {
            if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                C24750yX.A0G(onNewMessagesRendered, 0);
                listA07 = onNewMessagesRendered.A00;
                linkedHashMap = new LinkedHashMap();
                while (r4.hasNext()) {
                }
                if (linkedHashMap.isEmpty()) {
                }
            }
            throw C18P.A0c(str);
        }
        if (iHashCode == 2077481310 && str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
            OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
            C24750yX.A0G(onInitialMessagesRendered, 0);
            listA07 = onInitialMessagesRendered.A00;
            linkedHashMap = new LinkedHashMap();
            for (InterfaceC164647mX interfaceC164647mX : listA07) {
                List listA00 = A00(interfaceC164647mX);
                if (!listA00.isEmpty()) {
                    linkedHashMap.put(((AbstractC187088rA) interfaceC164647mX).A08, listA00);
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            C130036Ac c130036Ac = this.A00;
            if (linkedHashMap.isEmpty()) {
                return;
            }
            C0WC c0wc = c130036Ac.A01;
            if (((Map) c0wc.getValue()).keySet().containsAll(linkedHashMap.keySet())) {
                return;
            }
            do {
                value = c0wc.getValue();
                linkedHashMapA04 = C05A.A04((Map) c0wc.getValue());
                linkedHashMapA04.putAll(linkedHashMap);
            } while (!c0wc.AH4(value, linkedHashMapA04));
            return;
        }
        throw C18P.A0c(str);
    }
}
